package upsa.dasi.es.Infraestructure.persistence;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import es.upsa.dasi.domain.excep.ConstraintViolationException;
import es.upsa.dasi.domain.excep.EntityNotFoundException;
import es.upsa.dasi.domain.excep.NonControledSQLException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import upsa.dasi.es.adapter.rest.outputDao.DataBaseDao;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class DataBaseDaoImp implements DataBaseDao {

    @Inject
    DataSource dataSource;
    @Override
    public List<Coche> findAll() throws AppException {

        List<Coche> coches = new ArrayList<>();
        final String SQL = """
                SELECT c.id , c.id_marca, c.modelo, c.ano, c.precio, c.descripcion
                 FROM coche c
                """;
        try(Connection connection = dataSource.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery( SQL )
        ){
            while (resultSet.next()){
                coches.add(Coche.builder()
                        .withId( resultSet.getString(1) )
                        .withMarca( resultSet.getString(2) )
                        .withModelo( resultSet.getString(3) )
                        .withAno( resultSet.getInt(4) )
                        .withPrecio( resultSet.getDouble(5) )
                        .withDescripcion( resultSet.getString(6) )
                        .build());

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return coches;
    }

    @Override
    public Optional<Coche> findCocheById(String id) throws AppException {


        final String SQL = """
                           SELECT c.id , c.id_marca, c.modelo, c.ano, c.precio, c.descripcion
                            FROM coche c 
                            WHERE c.id = ? 
                           """;
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQL)
        )
        {
            preparedStatement.setString(1, id);
            try ( ResultSet resultSet = preparedStatement.executeQuery() )
            {
                if ( !resultSet.next() ) return Optional.empty();
                return Optional.of( Coche.builder()
                        .withId( resultSet.getString(1) )
                        .withMarca( resultSet.getString(2) )
                        .withModelo( resultSet.getString(3) )
                        .withAno( resultSet.getInt(4) )
                        .withPrecio( resultSet.getDouble(5) )
                        .withDescripcion( resultSet.getString(6) )
                        .build() );
            }

        } catch (SQLException sqlException)
        {
            throw manageSQLExceptions( sqlException );
        }

    }


    @Override
    public Coche updateCoche(Coche coche) throws AppException {

        final String SQL = """
                
                UPDATE coche
                                   SET 
                                     id_marca = ?,
                                    modelo = ?,
                                    ano = ?,
                                     precio = ?,
                                     descripcion = ?
                                     WHERE id = ?      
                """;
        try(Connection connection=dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
        ){

            preparedStatement.setString(1, coche.marca());
            preparedStatement.setString(2, coche.modelo());
            preparedStatement.setInt(3, coche.ano());
            preparedStatement.setDouble(4,coche.precio());
            preparedStatement.setString(5, coche.descripcion());
            preparedStatement.setString(6, coche.id());
            int count = preparedStatement.executeUpdate();
            if (count ==0) throw new EntityNotFoundException("No existe el coche con indentificador " + coche.id());
            return  coche;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void deleteCocheById(String id) throws AppException  {
        final String SQL = """
                           DELETE 
                             FROM coche
                            WHERE id = ? 
                           """;
        try (Connection connection = dataSource.getConnection();
    PreparedStatement preparedStatement = connection.prepareStatement(SQL)
            )
    {
        preparedStatement.setString(1, id);
        int count = preparedStatement.executeUpdate();
        if ( count == 0 ) throw new EntityNotFoundException("No existe el coche con identificador " + id);

    } catch (SQLException sqlException)
    {
        throw manageSQLExceptions(sqlException);
    }
}

    @Override
    public Coche insertCoche(Coche coche) throws AppException
    {
        final String SQL = """
                       INSERT INTO COCHE(ID, MODELO, ANO, PRECIO, ID_MARCA,DESCRIPCION)
                       VALUES (nextval('seq_coches'), ?, ?, ?, ?, ?)
                           """;
        String[] columns = {"id"};
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQL, columns)
        )
        {
            preparedStatement.setString(1, coche.modelo());
            preparedStatement.setInt(2, coche.ano());
            preparedStatement.setDouble(3, coche.precio());
            preparedStatement.setString(4, coche.marca());
            preparedStatement.setString(5, coche.descripcion());
            preparedStatement.executeUpdate();
            try ( ResultSet generatedKeys = preparedStatement.getGeneratedKeys() )
            {

                if (generatedKeys.next()) {
                    return coche.withId(generatedKeys.getString(1));
                } else {
                    throw new AppException("No se pudo obtener el ID generado del coche");
                }
            }

        } catch (SQLException sqlException)
        {
            throw manageSQLExceptions(sqlException);
        }

    }
    private AppException manageSQLExceptions(SQLException sqlException)
    {
        String message = sqlException.getMessage();

        if      ( message.contains("FK_COCHE_MARCA") )   return new ConstraintViolationException("El coche debe tener una marca especificada");
        else if ( message.contains("NN_COCHE.MODELO") )  return new ConstraintViolationException("El coche debe tener un modelo especificado");
        else if ( message.contains("NN_COCHE.ANO") )   return new ConstraintViolationException("El coche debe tener un año especificado");
        else if ( message.contains("NN_COCHE.PRECIO") ) return new ConstraintViolationException("El coche debe tener un precio especificado");


        return new NonControledSQLException(sqlException);
    }


}

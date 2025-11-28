package es.upsa.dasi.persistence;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import es.upsa.dasi.domain.excep.ConstraintViolationException;
import es.upsa.dasi.domain.excep.EntityNotFoundException;
import es.upsa.dasi.domain.excep.NonControledSQLException;
import es.upsa.dasi.rest.outputDao.DataBaseDao;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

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
    public List<Marca> findAll() throws AppException {

        List<Marca> marcas = new ArrayList<>();
        final String SQL = """ 
                            SELECT c.id , c.nombre, c.pais_origen
                            FROM marca c 
                """;
        try(Connection connection = dataSource.getConnection();
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery( SQL )
        ){
            while (resultSet.next()){
                marcas.add(Marca.builder()
                        .withId( resultSet.getString(1) )
                                .withNombre( resultSet.getString(2) )
                                .withPais_origen( resultSet.getString(3) )
                                .build() );

            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return marcas;
    }

    @Override
    public Optional<Marca> findMarcaById(String id) throws AppException {


        final String SQL = """
                           SELECT c.id , c.nombre, c.pais_origen
                            FROM marca c 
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
                return Optional.of( Marca.builder()
                        .withId( resultSet.getString(1) )
                        .withNombre( resultSet.getString(2) )
                        .withPais_origen( resultSet.getString(3) )
                        .build() );
            }

        } catch (SQLException sqlException)
        {
            throw manageSQLExceptions( sqlException );
        }

    }


    @Override
    public Marca updateMarca(Marca marca) throws AppException {

        final String SQL = """
                
                UPDATE marca
                                   SET 
                                     nombre = ?,
                                    pais_origen = ?
                                     WHERE id = ?      
                """;
        try(Connection connection=dataSource.getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SQL);
        ){

            preparedStatement.setString(1, marca.nombre());
            preparedStatement.setString(2, marca.pais_origen());
            preparedStatement.setString(3, marca.id());
            int count = preparedStatement.executeUpdate();
            if (count ==0) throw new EntityNotFoundException("No existe la marca con indentificador " + marca.id());
            return  marca;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public void deleteMarcaById(String id) throws AppException  {

        final String SQL = """
                           DELETE 
                             FROM marca
                            WHERE id = ? 
                           """;
        try (Connection connection = dataSource.getConnection();
    PreparedStatement preparedStatement = connection.prepareStatement(SQL)
            )
    {
        preparedStatement.setString(1, id);
        int count = preparedStatement.executeUpdate();
        if ( count == 0 ) throw new EntityNotFoundException("No existe la marca con identificador " + id);

    } catch (SQLException sqlException)
    {
        throw manageSQLExceptions(sqlException);
    }
}

    public Marca insertMarca(Marca marca) throws AppException
    {
        final String SQL = """
                       INSERT INTO MARCA(ID, NOMBRE, PAIS_ORIGEN)
                       VALUES (nextval('seq_marcas'), ?, ?)
                           """;
        String[] columns = {"id"};
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SQL, columns)
        )
        {
            preparedStatement.setString(1, marca.nombre());
            preparedStatement.setString(2, marca.pais_origen());
            preparedStatement.executeUpdate();
            try ( ResultSet generatedKeys = preparedStatement.getGeneratedKeys() )
            {

                if (generatedKeys.next()) {
                    return   marca.withId(generatedKeys.getString(1));
                } else {
                    throw new AppException("No se pudo obtener el ID generado de marca");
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

        if      ( message.contains("NN_MARCA.NOMBRE") )   return new ConstraintViolationException("La marca de tener un nombre");
        else if ( message.contains("NN_MARCA.PAIS_ORIGEN") )  return new ConstraintViolationException("La marca debe tener un pais de origen");


        return new NonControledSQLException(sqlException);
    }


}

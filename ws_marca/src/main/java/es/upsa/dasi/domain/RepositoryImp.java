package es.upsa.dasi.domain;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import es.upsa.dasi.rest.outputDao.DataBaseDao;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class RepositoryImp implements Repository{

    @Inject
    DataBaseDao dataBaseDao;
    @Override
    public List<Marca> findAll() throws AppException
    {
        return  dataBaseDao.findAll();
    }

    @Override
    public Optional<Marca> findMarcaById(String id) throws AppException
    {
        return dataBaseDao.findMarcaById(id);
    }

    @Override
    public void deleteMarcaById(String id) throws AppException
    {
        dataBaseDao.deleteMarcaById( id );
    }

    @Override
    public Marca save(Marca marca) throws AppException
    {
        if (marca.id() == null ) return dataBaseDao.insertMarca(marca);
        else                         return dataBaseDao.updateMarca(marca);

    }
}

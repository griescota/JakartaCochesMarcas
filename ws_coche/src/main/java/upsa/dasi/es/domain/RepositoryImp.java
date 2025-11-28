package upsa.dasi.es.domain;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import upsa.dasi.es.adapter.rest.outputDao.DataBaseDao;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class RepositoryImp implements Repository{

    @Inject
    DataBaseDao databaseDao;
    @Override
    public List<Coche> findAll() throws AppException
    {
        return databaseDao.findAll();
    }

    @Override
    public Optional<Coche> findCocheById(String id) throws AppException
    {
        return databaseDao.findCocheById(id);
    }

    @Override
    public void deleteCocheById(String id) throws AppException
    {
        databaseDao.deleteCocheById( id );
    }

    @Override
    public Coche save(Coche coche) throws AppException
    {
        if (coche.id() == null ) return databaseDao.insertCoche(coche);
        else                         return databaseDao.updateCoche(coche);

    }
}

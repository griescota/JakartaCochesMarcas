package upsa.dasi.es.adapter.rest.outputDao;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;
import java.util.Optional;

public interface DataBaseDao
{
    public List<Coche> findAll() throws AppException;

    Optional<Coche> findCocheById(String id) throws AppException;
    Coche insertCoche(Coche coche) throws AppException;
    Coche updateCoche(Coche coche) throws AppException;

    void deleteCocheById(String id) throws AppException;
}
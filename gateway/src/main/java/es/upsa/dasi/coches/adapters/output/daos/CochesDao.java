package es.upsa.dasi.coches.adapters.output.daos;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CochesDao
{
    public List<Coche> findAll() throws AppException;
    public List<Coche> findAll(Collection<String> ids) throws AppException;

    Optional<Coche> findCocheById(String id) throws AppException;

    Coche insertCoche(Coche coche) throws AppException;

    Coche updateCoche(Coche coche) throws AppException;

    void deleteCocheById(String id) throws AppException;
}

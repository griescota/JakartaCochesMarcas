package upsa.dasi.es.domain;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;
import java.util.Optional;

public interface Repository {
    List<Coche> findAll()throws AppException;

    Optional<Coche> findCocheById(String id) throws AppException;

    void deleteCocheById(String id) throws AppException;

    Coche save(Coche coche ) throws AppException;



}

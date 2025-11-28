package es.upsa.dasi.domain;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;
import java.util.Optional;

public interface Repository {
    List<Marca> findAll()throws AppException;

    Optional<Marca> findMarcaById(String id) throws AppException;

    void deleteMarcaById(String id) throws AppException;

    Marca save(Marca marca ) throws AppException;



}

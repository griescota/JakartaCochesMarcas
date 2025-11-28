package es.upsa.dasi.rest.outputDao;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;
import java.util.Optional;

public interface DataBaseDao
{
    public List<Marca> findAll() throws AppException;

    Optional<Marca> findMarcaById(String id) throws AppException;
    Marca insertMarca(Marca marca) throws AppException;
    Marca updateMarca(Marca marca) throws AppException;

    void deleteMarcaById(String id) throws AppException;
}
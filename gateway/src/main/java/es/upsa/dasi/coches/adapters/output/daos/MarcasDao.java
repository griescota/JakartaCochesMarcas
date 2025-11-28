package es.upsa.dasi.coches.adapters.output.daos;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;


import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface MarcasDao
{
    List<Marca> findAll() throws AppException;

    List<Marca> findMarcaByIds(Collection<String> ids) throws AppException;
    Optional<Marca> findMarcaById(String id) throws AppException;

    Marca insertMarca(Marca marca) throws AppException;
    Marca updateMarca(Marca marca) throws AppException;
    void deleteMarcaById(String id) throws AppException;
}

package es.upsa.dasi.coches.domain;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface Repository
{

    //// Coches

    List<Coche> findAllCoche() throws AppException;
    List<Coche> findCocheByIds(Collection<String> ids) throws AppException;
    Coche save(Coche coche) throws AppException;
    Optional<Coche> findCocheById(String id) throws AppException;
    void deleteCocheById(String id) throws AppException;



    ///Marca

    List<Marca> findAllMarca() throws AppException;
    List<Marca> findMarcaByIds(Collection<String> ids) throws AppException;
    Optional<Marca> findMarcaById(String id) throws AppException;
    Marca save(Marca marca) throws AppException;
    void deleteMarcaById(String id) throws AppException;






}

package es.upsa.dasi.coche.domain;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface Repository {

    List<Coche> findCoche() throws AppException;

   List<Marca> findMarca() throws AppException;
    Coche findCocheById(String idCoche) throws AppException;

    Coche save(Coche coche) throws AppException;

    void deleteMarcaById(String idMarca) throws AppException;
    Marca findMarcaById(String idMarca) throws AppException;

    Marca save(Marca marca) throws AppException;

    void deleteCocheById(String idCoche) throws AppException;


}

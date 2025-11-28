package es.upsa.dasi.coche.resource.output.dao;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface Dao {
    public List<Coche> findCoche() throws AppException;

    Coche findCocheById(String idCoche) throws AppException;

    Coche updateCoche(Coche coche) throws AppException;
    Coche inserCoche(Coche coche) throws AppException;
    void deleteCocheById(String idCoche) throws AppException;
    List<Marca> findMarca() throws AppException;
    Marca findMarcaById(String idMarca) throws AppException;

    Marca updateMarca(Marca marca) throws AppException;
    Marca inserMarca(Marca marca) throws AppException;
    void deleteMarcaById(String idMarca) throws AppException;
}

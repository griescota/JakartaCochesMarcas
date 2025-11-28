package es.upsa.dasi.coche.domain.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.resource.output.dao.Dao;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Objects;

@ApplicationScoped
public class RepositoryImpl implements Repository {
    @Inject
    Dao dao;


    @Override
    public List<Coche> findCoche() throws AppException {
        return dao.findCoche();
    }


    @Override
    public List<Marca> findMarca() throws AppException {
        return dao.findMarca();
    }

    @Override
    public Coche findCocheById(String idCoche) throws AppException {
        return dao.findCocheById(idCoche);
    }

    @Override
    public Coche save(Coche coche) throws AppException {
        return Objects.isNull( coche.id() )? dao.inserCoche(coche) : dao.updateCoche(coche);
    }

    @Override
    public void deleteMarcaById(String idMarca) throws AppException {
        dao.deleteMarcaById(idMarca);
    }

    @Override
    public Marca findMarcaById(String idMarca) throws AppException {
        return dao.findMarcaById(idMarca);
    }

    @Override
    public Marca save(Marca marca) throws AppException {
        return  Objects.isNull( marca.id() )? dao.inserMarca(marca) : dao.updateMarca(marca);
    }

    @Override
    public void deleteCocheById(String idCoche) throws AppException {
         dao.deleteCocheById(idCoche);
    }
}

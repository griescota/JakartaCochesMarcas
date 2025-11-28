package es.upsa.dasi.coches.domain.impl;

import es.upsa.dasi.coches.adapters.output.daos.CochesDao;
import es.upsa.dasi.coches.adapters.output.daos.MarcasDao;
import es.upsa.dasi.coches.application.mappers.Mappers;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class RepositoryImpl implements Repository
{
    @Inject
    CochesDao cochesDao;

    @Inject
    MarcasDao marcasDao;



    @Inject
    Mappers mappers;


    //// Coches

    @Override
    public List<Coche> findAllCoche() throws AppException
    {
        return cochesDao.findAll();
    }

    @Override
    public List<Coche> findCocheByIds(Collection<String> ids) throws AppException
    {
        return cochesDao.findAll(ids);
    }

    @Override
    public Optional<Coche> findCocheById(String id) throws AppException
    {
        return cochesDao.findCocheById(id);
    }

    @Override
    public void deleteCocheById(String id) throws AppException
    {
        cochesDao.deleteCocheById( id );
    }

    @Override
    public Coche save(Coche coche) throws AppException
    {
        if ( coche.id() == null ) return cochesDao.insertCoche(coche);
        else                         return cochesDao.updateCoche(coche);

    }




    ////Marca

    @Override
    public List<Marca> findAllMarca() throws AppException
    {
        return marcasDao.findAll();
    }

    @Override
    public List<Marca> findMarcaByIds(Collection<String> ids) throws AppException
    {
        return marcasDao.findMarcaByIds(ids);
    }

    @Override
    public Optional<Marca> findMarcaById(String id) throws AppException
    {
        return marcasDao.findMarcaById(id);
    }

    @Override
    public Marca save(Marca marca) throws AppException
    {
        if (  marca.id() == null ) return marcasDao.insertMarca(marca);
        else                         return marcasDao.updateMarca(marca);
    }

    @Override
    public void deleteMarcaById(String id) throws AppException
    {
        marcasDao.deleteMarcaById(id);
    }



}

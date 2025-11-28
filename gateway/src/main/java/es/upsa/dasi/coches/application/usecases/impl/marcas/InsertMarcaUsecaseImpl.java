package es.upsa.dasi.coches.application.usecases.impl.marcas;

import es.upsa.dasi.coches.application.usecases.marcas.InsertMarcaUsecase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class InsertMarcaUsecaseImpl implements InsertMarcaUsecase
{
    @Inject
    Repository repository;

    @Override
    public Marca execute(Marca marca) throws AppException
    {
        return repository.save(marca);
    }
}

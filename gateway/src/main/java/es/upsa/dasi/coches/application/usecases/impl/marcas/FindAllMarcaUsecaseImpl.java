package es.upsa.dasi.coches.application.usecases.impl.marcas;

import es.upsa.dasi.coches.application.usecases.marcas.FindAllMarcaUsecase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class FindAllMarcaUsecaseImpl implements FindAllMarcaUsecase
{
    @Inject
    Repository repository;

    @Override
    public List<Marca> execute() throws AppException
    {
        return repository.findAllMarca();
    }
}

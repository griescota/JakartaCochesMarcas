package es.upsa.dasi.coches.application.usecases.impl.marcas;


import es.upsa.dasi.coches.application.usecases.marcas.FindMarcaByIdUsecase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Optional;

@ApplicationScoped
public class FindMarcaByIdUsecaseImpl implements FindMarcaByIdUsecase
{
    @Inject
    Repository repository;

    @Override
    public Optional<Marca> execute(String id) throws AppException
    {
        return repository.findMarcaById(id);
    }
}

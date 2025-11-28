package es.upsa.dasi.coches.application.usecases.impl.coches;

import es.upsa.dasi.coches.application.usecases.coches.FindCocheByIdUsecase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Optional;

@ApplicationScoped
public class FindCocheByIdUsecaseImpl implements FindCocheByIdUsecase
{
    @Inject
    Repository repository;

    @Override
    public Optional<Coche> execute(String id) throws AppException
    {
        return repository.findCocheById(id);
    }
}

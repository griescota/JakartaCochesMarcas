package es.upsa.dasi.coches.application.usecases.impl.coches;

import es.upsa.dasi.coches.application.usecases.coches.InsertCocheUseCase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class InsertCocheUseCaseImpl implements InsertCocheUseCase
{
    @Inject
    Repository repository;


    @Override
    public Coche execute(Coche coche) throws AppException
    {
        return repository.save(coche);
    }
}

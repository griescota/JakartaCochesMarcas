package es.upsa.dasi.coches.application.usecases.impl.coches;

import es.upsa.dasi.coches.application.usecases.coches.FindAllCochesUsecase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class FindAllCocheUsecaseImpl implements FindAllCochesUsecase
{
    @Inject
    Repository repository;

    @Override
    public List<Coche> execute()  throws AppException
    {
        return repository.findAllCoche();
    }
}

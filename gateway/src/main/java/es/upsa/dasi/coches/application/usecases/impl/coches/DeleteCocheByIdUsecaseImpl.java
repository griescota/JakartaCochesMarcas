package es.upsa.dasi.coches.application.usecases.impl.coches;


import es.upsa.dasi.coches.application.usecases.coches.DeleteCocheByIdUsecase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteCocheByIdUsecaseImpl implements DeleteCocheByIdUsecase
{
    @Inject
    Repository repository;

    @Override
    public void execute(String id) throws AppException
    {
        repository.deleteCocheById(id);
    }
}

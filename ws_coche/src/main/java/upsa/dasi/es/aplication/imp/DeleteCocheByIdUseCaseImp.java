package upsa.dasi.es.aplication.imp;

import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import upsa.dasi.es.aplication.DeleteCocheByIdUseCase;
import upsa.dasi.es.domain.Repository;


@ApplicationScoped
public class DeleteCocheByIdUseCaseImp implements DeleteCocheByIdUseCase {
    @Inject
    Repository repository;

    @Override
    public void execute(String id) throws AppException
    {
        repository.deleteCocheById(id);
    }
}

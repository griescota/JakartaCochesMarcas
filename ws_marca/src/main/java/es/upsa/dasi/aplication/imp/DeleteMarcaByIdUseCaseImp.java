package es.upsa.dasi.aplication.imp;

import es.upsa.dasi.aplication.DeleteMarcaByIdUseCase;
import es.upsa.dasi.domain.Repository;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;



@ApplicationScoped
public class DeleteMarcaByIdUseCaseImp implements DeleteMarcaByIdUseCase {
    @Inject
    Repository repository;

    @Override
    public void execute(String id) throws AppException
    {
        repository.deleteMarcaById(id);
    }
}

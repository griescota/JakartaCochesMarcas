package es.upsa.dasi.coches.application.usecases.impl.marcas;

import es.upsa.dasi.coches.application.usecases.marcas.DeleteMarcaByIdUsecase;
import es.upsa.dasi.coches.domain.Repository;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteMarcaByIdUsecaseImpl implements DeleteMarcaByIdUsecase
{
    @Inject
    Repository repository;

    @Override
    public void execute(String id) throws AppException
    {
        repository.deleteMarcaById(id);
    }
}

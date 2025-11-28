package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.DeleteMarcaByIdUseCase;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteMarcaByIdUseCaseImpl implements DeleteMarcaByIdUseCase {
    @Inject
    Repository repository;
    @Override
    public void execute(String idMarca) throws AppException {
        repository.deleteMarcaById(idMarca);

    }
}

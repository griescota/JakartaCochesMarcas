package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.DeleteCocheByIdUseCase;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class DeleteCocheByIdUseCaseImpl implements DeleteCocheByIdUseCase
{
    @Inject
    Repository repository;


    @Override
    public void execute(String idCoche) throws AppException
    {
        repository.deleteCocheById(idCoche);
    }
}

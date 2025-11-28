package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.FindCocheByIdUseCase;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindCocheByIdUseCaseImpl implements FindCocheByIdUseCase
{
    @Inject
    Repository repository;

    @Override
    public Coche execute(String idCoche) throws AppException
    {
        return repository.findCocheById(idCoche);
    }
}

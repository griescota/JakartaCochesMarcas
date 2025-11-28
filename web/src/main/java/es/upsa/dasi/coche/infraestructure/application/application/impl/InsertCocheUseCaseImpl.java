package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.InsertCocheUseCase;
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

package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.FindCocheUseCase;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class FindCocheUseCaseImpl implements FindCocheUseCase
{
    @Inject
    Repository repository;


    @Override
    public List<Coche> execute() throws AppException {
        return repository.findCoche();
    }
}

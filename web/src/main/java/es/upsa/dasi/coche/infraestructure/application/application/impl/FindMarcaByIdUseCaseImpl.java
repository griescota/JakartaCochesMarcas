package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.FindMarcaByIdUseCase;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class FindMarcaByIdUseCaseImpl implements FindMarcaByIdUseCase {
    @Inject
    Repository repository;
    @Override
    public Marca execute(String idMarca) throws AppException {
        return repository.findMarcaById(idMarca);
    }
}

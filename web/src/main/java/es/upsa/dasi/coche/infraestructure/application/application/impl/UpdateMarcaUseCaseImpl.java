package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.UpdateMarcaUseCase;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateMarcaUseCaseImpl implements UpdateMarcaUseCase {
    @Inject
    Repository repository;
    @Override
    public Marca execute(Marca marca) throws AppException {
        return repository.save(marca);
    }
}

package es.upsa.dasi.coche.infraestructure.application.application.impl;

import es.upsa.dasi.coche.domain.Repository;
import es.upsa.dasi.coche.infraestructure.application.application.FindMarcaUseCase;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class FindMarcaUseCaseImpl implements FindMarcaUseCase
{
    @Inject
    Repository repository;

    @Override
    public List<Marca> execute() throws AppException
    {
        return repository.findMarca();
    }
}

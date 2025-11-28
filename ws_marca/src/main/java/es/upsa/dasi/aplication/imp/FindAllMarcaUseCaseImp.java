package es.upsa.dasi.aplication.imp;

import es.upsa.dasi.aplication.FindAllMarcaUseCase;
import es.upsa.dasi.domain.Repository;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;


import java.util.List;


@ApplicationScoped
public class FindAllMarcaUseCaseImp implements FindAllMarcaUseCase {
    @Inject
    Repository repository;
    @Override
    public List<Marca> execute() throws AppException {
        return repository.findAll();
    }
}
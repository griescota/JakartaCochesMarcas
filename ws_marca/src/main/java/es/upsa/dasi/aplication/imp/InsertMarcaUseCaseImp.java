package es.upsa.dasi.aplication.imp;

import es.upsa.dasi.aplication.InsertMarcaUseCase;
import es.upsa.dasi.domain.Repository;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;



@ApplicationScoped

public class InsertMarcaUseCaseImp implements InsertMarcaUseCase {
    @Inject
    Repository repository;
    @Override
    public Marca execute(Marca marca) throws AppException {
        return repository.save(marca);
    }
}


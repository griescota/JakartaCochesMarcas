package es.upsa.dasi.aplication.imp;

import es.upsa.dasi.aplication.FindMarcaByIdUseCase;
import es.upsa.dasi.domain.Repository;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Optional;


@ApplicationScoped
public class FindMarcaByIdUseCaseImp implements FindMarcaByIdUseCase {
    @Inject
    Repository repository;

    @Override
    public Optional<Marca> execute(String id) throws AppException {
        return repository.findMarcaById(id);
    }
}


package upsa.dasi.es.aplication.imp;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import upsa.dasi.es.aplication.FindCocheByIdUseCase;
import upsa.dasi.es.domain.Repository;

import java.util.Optional;


@ApplicationScoped
public class FindCocheByIdUseCaseImp implements FindCocheByIdUseCase {
    @Inject
    Repository repository;

    @Override
    public Optional<Coche> execute(String id) throws AppException {
        return repository.findCocheById(id);
    }
}


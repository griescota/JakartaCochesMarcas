package upsa.dasi.es.aplication.imp;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import upsa.dasi.es.aplication.InsertCocheUseCase;
import upsa.dasi.es.domain.Repository;


@ApplicationScoped

public class InsertCocheUseCaseImp implements InsertCocheUseCase {
    @Inject
    Repository repository;
    @Override
    public Coche execute(Coche coche) throws AppException {
        return repository.save(coche);
    }
}


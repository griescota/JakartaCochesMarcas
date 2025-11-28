package upsa.dasi.es.aplication.imp;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import upsa.dasi.es.aplication.FindAllCochesUseCase;
import upsa.dasi.es.domain.Repository;

import java.util.List;


@ApplicationScoped
public class FindAllCochesUseCaseImp implements FindAllCochesUseCase {
    @Inject
    Repository repository;
    @Override
    public List<Coche> execute() throws AppException {
        return repository.findAll();
    }
}
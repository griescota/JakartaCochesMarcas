package upsa.dasi.es.aplication.imp;

import es.upsa.dasi.domain.entities.Coche;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import upsa.dasi.es.aplication.UpdateCocheUseCase;
import upsa.dasi.es.domain.Repository;

@ApplicationScoped
public class UpdateCocheUseCaseImp implements UpdateCocheUseCase {
    @Inject
    Repository repository;

    public Coche execute(Coche coche) throws Exception{
        return repository.save(coche);
    }

}
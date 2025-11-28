package es.upsa.dasi.aplication.imp;

import es.upsa.dasi.aplication.UpdateMarcaUseCase;
import es.upsa.dasi.domain.Repository;
import es.upsa.dasi.domain.entities.Marca;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UpdateMarcaUseCaseImp implements UpdateMarcaUseCase {
    @Inject
    Repository repository;

    public Marca execute(Marca marca) throws Exception{
        return repository.save(marca);
    }

}
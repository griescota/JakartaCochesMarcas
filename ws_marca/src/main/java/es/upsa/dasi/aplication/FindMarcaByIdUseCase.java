package es.upsa.dasi.aplication;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.Optional;

public interface FindMarcaByIdUseCase {
    Optional<Marca> execute(String id) throws AppException;
}

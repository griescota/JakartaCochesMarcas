package upsa.dasi.es.aplication;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import java.util.Optional;

public interface FindCocheByIdUseCase {
    Optional<Coche> execute(String id) throws AppException;
}

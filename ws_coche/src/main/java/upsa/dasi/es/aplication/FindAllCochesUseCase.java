package upsa.dasi.es.aplication;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface FindAllCochesUseCase {
    List<Coche> execute() throws AppException;
}

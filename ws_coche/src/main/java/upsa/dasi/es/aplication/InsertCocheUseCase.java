package upsa.dasi.es.aplication;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

public interface InsertCocheUseCase {
    public Coche execute(Coche coche ) throws AppException;
}

package upsa.dasi.es.aplication;

import es.upsa.dasi.domain.excep.AppException;

public interface DeleteCocheByIdUseCase {
    void execute(String id) throws AppException;
}

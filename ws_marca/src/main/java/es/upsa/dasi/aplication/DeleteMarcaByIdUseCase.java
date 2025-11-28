package es.upsa.dasi.aplication;

import es.upsa.dasi.domain.excep.AppException;

public interface DeleteMarcaByIdUseCase {
    void execute(String id) throws AppException;
}

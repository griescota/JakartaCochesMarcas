package es.upsa.dasi.coche.infraestructure.application.application;

import es.upsa.dasi.domain.excep.AppException;

public interface DeleteMarcaByIdUseCase {
    public void execute(String idMarca) throws AppException;
}

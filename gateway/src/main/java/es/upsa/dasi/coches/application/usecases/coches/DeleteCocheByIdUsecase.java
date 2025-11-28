package es.upsa.dasi.coches.application.usecases.coches;

import es.upsa.dasi.domain.excep.AppException;

public interface DeleteCocheByIdUsecase
{
    void execute(String id) throws AppException;
}

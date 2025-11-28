package es.upsa.dasi.coches.application.usecases.marcas;


import es.upsa.dasi.domain.excep.AppException;

public interface DeleteMarcaByIdUsecase
{
    void execute(String id) throws AppException;
}

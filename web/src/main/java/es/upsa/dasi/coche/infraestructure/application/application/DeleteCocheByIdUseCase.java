package es.upsa.dasi.coche.infraestructure.application.application;


import es.upsa.dasi.domain.excep.AppException;

public interface DeleteCocheByIdUseCase
{
    public void execute(String idCoche) throws AppException;
}

package es.upsa.dasi.coche.infraestructure.application.application;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

public interface FindCocheByIdUseCase
{
    Coche execute(String idCoche) throws AppException;
}

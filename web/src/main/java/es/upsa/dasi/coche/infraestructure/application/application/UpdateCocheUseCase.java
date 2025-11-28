package es.upsa.dasi.coche.infraestructure.application.application;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;


public interface UpdateCocheUseCase
{
    public Coche execute(Coche coche) throws AppException;
}

package es.upsa.dasi.coche.infraestructure.application.application;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface FindCocheUseCase
{
    public List<Coche> execute() throws AppException;
}

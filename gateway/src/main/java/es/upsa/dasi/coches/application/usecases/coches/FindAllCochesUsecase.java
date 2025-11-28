package es.upsa.dasi.coches.application.usecases.coches;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface FindAllCochesUsecase
{
    public List<Coche> execute() throws AppException;
}

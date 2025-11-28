package es.upsa.dasi.coche.infraestructure.application.application;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface FindMarcaUseCase
{
    public List<Marca> execute() throws AppException;
}

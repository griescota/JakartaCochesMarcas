package es.upsa.dasi.coches.application.usecases.marcas;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface FindAllMarcaUsecase
{
    public List<Marca> execute() throws AppException;
}

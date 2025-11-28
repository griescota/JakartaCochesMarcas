package es.upsa.dasi.coches.application.usecases.marcas;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

public interface UpdateMarcaByIdUsecase
{
    public Marca execute(Marca marca) throws AppException;
}

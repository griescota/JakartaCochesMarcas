package es.upsa.dasi.coches.application.usecases.marcas;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import java.util.Optional;

public interface FindMarcaByIdUsecase
{
    public Optional<Marca> execute(String id) throws AppException;
}

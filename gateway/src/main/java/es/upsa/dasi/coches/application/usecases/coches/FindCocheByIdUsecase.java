package es.upsa.dasi.coches.application.usecases.coches;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;


import java.util.Optional;

public interface FindCocheByIdUsecase
{
    Optional<Coche> execute(String id) throws AppException;
}

package es.upsa.dasi.aplication;

import es.upsa.dasi.domain.entities.Marca;

public interface UpdateMarcaUseCase {
    Marca execute(Marca marca) throws  Exception;
}

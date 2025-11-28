package es.upsa.dasi.aplication;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

import java.util.List;

public interface FindAllMarcaUseCase {
    List<Marca> execute() throws AppException;
}

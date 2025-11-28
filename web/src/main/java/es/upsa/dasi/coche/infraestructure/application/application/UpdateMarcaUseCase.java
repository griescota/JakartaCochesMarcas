package es.upsa.dasi.coche.infraestructure.application.application;


import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;

public interface UpdateMarcaUseCase {
    public Marca execute(Marca marca) throws AppException;
}

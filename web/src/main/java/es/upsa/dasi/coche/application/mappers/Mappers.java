package es.upsa.dasi.coche.application.mappers;

import es.upsa.dasi.coche.application.CocheDto;
import es.upsa.dasi.coche.application.MarcaDto;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class Mappers {



    public CocheDto toCocheDto(Coche coche)
    {
        return CocheDto.builder()
                .withMarca(coche.marca())
                .withModelo(coche.modelo())
                .withAno(coche.ano())
                .withPrecio(coche.precio())
                .withDescripcion(coche.descripcion())
                .build();
    }


    public MarcaDto toMarcaDto(Marca marca)
    {
        return MarcaDto.builder()
                .withNombre(marca.nombre())
                .withPais_origen(marca.pais_origen())
                .build();
    }


}


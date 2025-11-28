package es.upsa.dasi.coches.application.mappers;

import es.upsa.dasi.coches.application.dtos.CocheDto;
import es.upsa.dasi.coches.application.dtos.MarcaDto;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.entities.Marca;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.function.BiFunction;
import java.util.function.Function;

@ApplicationScoped
public class Mappers
{
    public Function<Coche, CocheDto> mapToCocheDto = coche -> CocheDto.builder()

                                                                                        .withMarca(coche.marca())
                                                                                        .withModelo(coche.modelo())
                                                                                        .withAno(coche.ano())
                                                                                        .withPrecio(coche.precio())
                                                                                        .withDescripcion(coche.descripcion())
                                                                                     .build();

    public Function<CocheDto, Coche> mapToCoche = cocheDto -> Coche.builder()


                                                                                    .withMarca(cocheDto.getMarca())
                                                                                    .withModelo(cocheDto.getModelo())
                                                                                    .withAno(cocheDto.getAno())
                                                                                    .withPrecio(cocheDto.getPrecio())
                                                                                    .withDescripcion(cocheDto.getDescripcion())
                                                                                  .build();

    public BiFunction<String, CocheDto, Coche> toCoche = (idCoche, cocheDto) -> Coche.builder()
                                                                                                        .withId(idCoche)
                                                                                                        .withMarca(cocheDto.getMarca())
                                                                                                        .withModelo(cocheDto.getModelo())
                                                                                                        .withAno(cocheDto.getAno())
                                                                                                        .withPrecio(cocheDto.getPrecio())
                                                                                                        .withDescripcion(cocheDto.getDescripcion())
                                                                                                       .build();




    public Function<Marca, MarcaDto> mapToMarcaDto = marca -> MarcaDto.builder()
            .withNombre(marca.nombre())
            .withPais_origen(marca.pais_origen())
            .build();


    public Function<MarcaDto, Marca> mapToMarca = marcaDto -> Marca.builder()
            .withNombre(marcaDto.getNombre())
            .withPais_origen(marcaDto.getPais_origen())
            .build();

    public BiFunction<String, MarcaDto, Marca> toMarca = (idMarca, marcaDto) -> Marca.builder()
            .withId(idMarca)
            .withNombre(marcaDto.getNombre())
            .withPais_origen(marcaDto.getPais_origen())
            .build();

}

package upsa.dasi.es.adapter.rest.input.dtos.providers;

import lombok.Data;

@Data
public class CocheDto {


    private String marca;
    private String modelo;
    private int ano;
    private double precio;
    private String descripcion;
}
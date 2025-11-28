package es.upsa.dasi.coches.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(setterPrefix = "with")
public class CocheDto
{
    private String marca;
    private String modelo;
    private int ano;
    private double precio;
    private String descripcion;
}

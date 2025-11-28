package es.upsa.dasi.domain.entities;

import lombok.Builder;
import lombok.With;

@Builder(setterPrefix = "with")
@With
public record Coche(
        String id,
        String marca,
        String modelo,
        int ano,
        double precio,
        String descripcion
)
{}

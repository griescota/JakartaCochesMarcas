package es.upsa.dasi.domain.entities;

import lombok.Builder;
import lombok.With;

@Builder(setterPrefix = "with")
@With
public record Marca(
        String id,
        String nombre,
        String pais_origen
)
{}

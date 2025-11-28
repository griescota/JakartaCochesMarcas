package es.upsa.dasi.rest.input.dtos.providers;

import lombok.Builder;
import lombok.Data;

@Builder(setterPrefix = "with")
@Data
public class ErrorDto
{
    private String message;
}

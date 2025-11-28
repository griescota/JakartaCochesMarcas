package upsa.dasi.es.adapter.rest.input.dtos.providers;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(setterPrefix = "with")
public class ExceptionDto
{
    private String message;
}

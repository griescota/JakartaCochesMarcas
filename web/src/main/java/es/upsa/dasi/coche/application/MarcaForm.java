package es.upsa.dasi.coche.application;

import jakarta.mvc.binding.MvcBinding;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.ws.rs.FormParam;
import lombok.Data;

@Data
public class MarcaForm {

    @FormParam("nombre")
    @MvcBinding
    @NotBlank
    @Size(min = 2, max = 100)
    private String nombre;

    @FormParam("pais_origen")
    @MvcBinding
    @NotBlank
    @Size(min = 2, max = 200)
    private String pais_origen;
}

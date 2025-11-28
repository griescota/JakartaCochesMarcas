package es.upsa.dasi.coche.application;

import jakarta.mvc.binding.MvcBinding;
import jakarta.validation.constraints.*;
import jakarta.ws.rs.FormParam;
import lombok.Data;


@Data
public class CocheForm {

    @FormParam("marca")
    @MvcBinding
    @NotNull
    @NotBlank
    @Size(min = 2, max = 100)
    private String marca;

    @FormParam("modelo")
    @MvcBinding
    @NotNull
    @NotBlank
    @Size(min = 2, max = 100)
    private String modelo;

    @FormParam("ano")
    @MvcBinding
    private int ano;

    @FormParam("precio")
    @MvcBinding
    @DecimalMin(value = "0")
    @DecimalMax(value = "5")
    private double precio;

    @FormParam("descripcion")
    @MvcBinding
    @NotNull
    @NotBlank
    @Size(max = 100)
    private String descripcion;
}

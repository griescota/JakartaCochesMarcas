package es.upsa.dasi.coche.resource.input.controllers;


import es.upsa.dasi.coche.application.MarcaForm;
import es.upsa.dasi.coche.infraestructure.application.application.*;
import es.upsa.dasi.coche.resource.dtos.Action;

import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.mvc.*;
import jakarta.mvc.binding.BindingResult;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.Map;
@Path("/marcas")
@RequestScoped
public class MarcaController {




    @Inject
    Models models;
    @Inject
    MvcContext mvcContext;
    @Inject
    BindingResult bindingResult;

    @Inject
    FindMarcaUseCase findMarcaUseCase;

    @Inject
    FindMarcaByIdUseCase findMarcaByIdUseCase;
    @Inject
    UpdateMarcaUseCase updateMarcaUseCase;
    @Inject
    InsertMarcaUseCase insertMarcaUseCase;

    @Inject
    DeleteMarcaByIdUseCase deleteMarcaByIdUseCase;

    @GET
    @Controller
    @UriRef("getMarca")
    @View("/jsps/marcas.jsp")
    public void getMarcas() throws AppException {
        List<Marca> marcas = findMarcaUseCase.execute();
        models.put("marcas", marcas);
    }

    @GET
    @Path("/{idMarca}")
    @Controller
    @UriRef("getMarcaById")
    @View("/jsps/marca.jsp")
    public void getMarcaById(@PathParam("idMarca") String idMarca) throws AppException {
        Marca marca = findMarcaByIdUseCase.execute(idMarca);
        models.put("marca", marca);
        models.put("action", Action.SELECT);

    }


    @PUT
    @Path("/{idMarca}")
    @Controller
    @UriRef("updateMarcaById")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response updateMarcaById(@PathParam("idMarca")String idMarca,
                                    @FormParam("nombre") String nombre,
                                    @FormParam("pais_origen") String pais_origen) throws AppException
    {
        Marca marca = Marca.builder()
                .withId( idMarca)
                .withNombre(nombre)
                .withPais_origen(pais_origen)
                .build();

        Marca updatedMarca = updateMarcaUseCase.execute(marca);
        return Response.status(  Response.Status.SEE_OTHER )
                .location( mvcContext.uri("getMarcaById",  Map.of("idMarca", idMarca)))
                .build();

    }
    @POST
    @Controller
    @UriRef("insertMarca")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response insertMarca(@Valid @BeanParam MarcaForm marcaForm) throws AppException {
        if (bindingResult.isFailed()) {
            models.put("errores", bindingResult.getAllErrors());
            models.put("action", Action.INSERT);
            return Response.status(Response.Status.BAD_REQUEST).entity("/jsps/marca.jsp").build();
        }

        Marca marca = Marca.builder()
                .withId( null)
                .withNombre(marcaForm.getNombre())
                .withPais_origen(marcaForm.getPais_origen())
                .build();

        Marca insertedMarca = insertMarcaUseCase.execute(marca);
        return Response.status(Response.Status.SEE_OTHER)
                .location(mvcContext.uri("getMarca", Map.of("locale", mvcContext.getLocale())))
                .build();
    }
    @DELETE
    @Path("delete/{idMarca}")
    @Controller
    @UriRef("deleteMarcaById")
    public Response deleteMarca(@PathParam("idMarca") String idMarca) throws AppException
    {

        deleteMarcaByIdUseCase.execute(idMarca);
        return Response.status(  Response.Status.SEE_OTHER )
                .location( mvcContext.uri("getMarca", Map.of("locale", mvcContext.getLocale())))
                .build();

    }
}



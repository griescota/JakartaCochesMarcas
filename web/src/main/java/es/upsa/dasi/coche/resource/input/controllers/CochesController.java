package es.upsa.dasi.coche.resource.input.controllers;
import es.upsa.dasi.coche.application.CocheForm;
import es.upsa.dasi.coche.infraestructure.application.application.*;
import es.upsa.dasi.coche.resource.dtos.Action;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.mvc.binding.ParamError;
import jakarta.mvc.*;
import jakarta.mvc.binding.BindingResult;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@Path("/coches")
@RequestScoped
public class CochesController {

    @Inject
    Models models;
    @Inject
    MvcContext mvcContext;
    @Inject
    BindingResult bindingResult;

    @Inject
    FindCocheUseCase findCocheUseCase;

    @Inject
    FindCocheByIdUseCase findCocheByIdUseCase;
    @Inject
    UpdateCocheUseCase updateCocheUseCase;
    @Inject
    InsertCocheUseCase insertCocheUseCase;

    @Inject
    DeleteCocheByIdUseCase deleteCocheByIdUseCase;

    @GET
    @Controller
    @UriRef("getCoche")
    @View("/jsps/coches.jsp")
    public void getCoches() throws AppException {
        List<Coche> coches = findCocheUseCase.execute();
        models.put("coches", coches);
    }

    @GET
    @Path("/{idCoche}")
    @Controller
    @UriRef("getCocheById")
    @View("/jsps/coche.jsp")
    public void getCocheById(@PathParam("idCoche") String idCoche) throws AppException {
        Coche coche = findCocheByIdUseCase.execute(idCoche);
        models.put("coche", coche);
        models.put("action", Action.SELECT);


        //mvcContext.uri("getPeliculaById", Map.of("idPelicula", "353453"))

    }


    @PUT
    @Path("/{idCoche}")
    @Controller
    @UriRef("updateCocheById")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response updateCocheById(@PathParam("idCoche") String id,
                                    @FormParam("marca") String marca,
                                    @FormParam("modelo") String modelo,
                                    @FormParam("ano") int ano,
                                    @FormParam("precio") double precio,
                                    @FormParam("descripcion") String descripcion) throws AppException {
        Coche coche = Coche.builder()
                .withId(id)
                .withMarca(marca)
                .withModelo(modelo)
                .withAno(ano)
                .withPrecio(precio)
                .withDescripcion(descripcion)
                .build();

        Coche updatedCoche = updateCocheUseCase.execute(coche);
        return Response.status(Response.Status.SEE_OTHER)
                .location(mvcContext.uri("getCocheById", Map.of("idCoche", id)))
                .build();
    }
    @POST
    @Controller
    @UriRef("insertCoche")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response insertCoche(@Valid @BeanParam CocheForm cocheForm) throws AppException {
        Coche coche = Coche.builder()
                .withId(null)
                .withMarca(cocheForm.getMarca())
                .withModelo(cocheForm.getModelo())
                .withAno(cocheForm.getAno())
                .withPrecio(cocheForm.getPrecio())
                .withDescripcion(cocheForm.getDescripcion())
                .build();


      /*  if(bindingResult.isFailed()){
           /* Function function;
            List<Integer> integers = List.of(1,2,3,4,5);
            integers.stream()
                    .map(String::valueOf)
                    .map(Integer::valueOf )
                    .filter(numero->numero.intValue()>5)
                    .collect(Collectors.toMap())*//*

            Map<String, String> errores=bindingResult.getAllErrors()
                    .stream()
                    .collect(Collectors.toMap(ParamError::getParamName,ParamError::getMessage
                    ));
            models.put("coche",coche);
            models.put("action", Action.INSERT);
            models.put("errores",errores);

            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("/jsps/coche.jsps")
                    .build();
        }*/

        Coche insertedCoche = insertCocheUseCase.execute(coche);
        return Response.status(Response.Status.SEE_OTHER)
                .location(mvcContext.uri("getCoche", Map.of("locale", mvcContext.getLocale())))
                .build();
    }
    @DELETE
    @Path("delete/{idCoche}")
    @Controller
    @UriRef("deleteCocheById")
    public Response deleteCoche(@PathParam("idCoche") String idCoche) throws AppException
    {

        deleteCocheByIdUseCase.execute(idCoche);
        return Response.status(  Response.Status.SEE_OTHER )
                .location( mvcContext.uri("getCoche", Map.of("locale", mvcContext.getLocale())))
                .build();

    }
}




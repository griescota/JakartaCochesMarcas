package upsa.dasi.es.adapter.rest.input.dtos.providers;

import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import upsa.dasi.es.aplication.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RequestScoped
@Path("coches")
public class CochesResource {
    @Context
    UriInfo uriInfo;
    @Inject
    FindAllCochesUseCase findAllCoches;

    @Inject
    UpdateCocheUseCase updateCocheUseCase;
    @Inject
    FindCocheByIdUseCase findCocheByIdUseCase;



    @Inject
    InsertCocheUseCase insertCocheUseCase;


    @Inject
    DeleteCocheByIdUseCase deleteCocheByIdUseCase;


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() throws AppException {
        List<Coche> coches = findAllCoches.execute();
        return Response.ok()
                .entity(coches )
                .build();
    }

    @Path("{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public  Response findCocheById(@PathParam("id") String id) throws AppException
    {
        Optional<Coche> optional = findCocheByIdUseCase.execute(id);
        if ( optional.isEmpty() )
        {
            return Response.status( Response.Status.NOT_FOUND )
                    .build();
        }
        return Response.ok()
                .entity( optional.get() )
                .build();
    }


    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response insertCoche (CocheDto cocheDto) throws AppException
    {
        Coche coche = Coche.builder()
                .withModelo(cocheDto.getModelo())
                .withMarca(cocheDto.getMarca())
                .withAno(cocheDto.getAno())
                .withPrecio(cocheDto.getPrecio())
                .withDescripcion(cocheDto.getDescripcion())
                .build();
        Coche newCoche = insertCocheUseCase.execute(coche);

        URI newCocheUri = uriInfo.getAbsolutePathBuilder()
                .path("/{id}")
                .resolveTemplate("id", newCoche.id())
                .build();


        return Response.created( newCocheUri )
                .entity( newCoche )
                .build();
    }


    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response replaceCoche (@PathParam("id") String id ,CocheDto cocheDto) throws Exception {

        Coche coche = Coche.builder()
                .withId(id)
                .withMarca(cocheDto.getMarca())
                .withModelo(cocheDto.getModelo())
                .withAno(cocheDto.getAno())
                .withPrecio(cocheDto.getPrecio())
                .withDescripcion(cocheDto.getDescripcion())
                .build();
       Coche updateCoche = updateCocheUseCase.execute(coche);

        return Response.ok()
                .entity( updateCoche )
                .build();
    }

    @DELETE
    @Path("{id}")
    public Response deleteCocheById(@PathParam("id") String id) throws AppException
    {
        deleteCocheByIdUseCase.execute(id);
        return Response.noContent()
                .build();
    }





}
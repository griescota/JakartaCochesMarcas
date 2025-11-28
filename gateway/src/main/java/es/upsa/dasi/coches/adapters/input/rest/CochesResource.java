package es.upsa.dasi.coches.adapters.input.rest;

import es.upsa.dasi.coches.application.dtos.CocheDto;
import es.upsa.dasi.coches.application.dtos.ErrorDto;
import es.upsa.dasi.coches.application.mappers.Mappers;
import es.upsa.dasi.coches.application.usecases.coches.*;
import es.upsa.dasi.domain.entities.Coche;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.Optional;

@Path("/coches")
public class CochesResource
{
    @Context
    UriInfo uriInfo;

    @Inject
    Mappers mappers;

    @Inject
    FindAllCochesUsecase findAllCoche;

    @Inject
    FindCocheByIdUsecase findCocheByIdUsecase;

    @Inject
    InsertCocheUseCase insertCocheUseCase;

    @Inject
    UpdateCocheUsecase updateCocheUsecase;

    @Inject
    DeleteCocheByIdUsecase deleteCocheByIdUsecase;




    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() throws AppException
    {
        return Response.ok()
                       .entity( findAllCoche.execute() )
                       .build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addCoche(CocheDto cocheDto) throws AppException
    {
        Coche coche = mappers.mapToCoche.apply(cocheDto);
        Coche newCoche= insertCocheUseCase.execute(coche);

        URI newCocheUri = uriInfo.getAbsolutePathBuilder()
                                    .path("/{id}")
                                    .resolveTemplate("id", newCoche.id())
                                    .build();

        return Response.created( newCocheUri )
                       .entity( newCoche )
                       .build();
    }

    @Path("{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findCocheById(@PathParam("id") String id) throws AppException
    {
        Optional<Coche> optional = findCocheByIdUsecase.execute(id);
        if ( optional.isEmpty() )
        {
            return Response.status( Response.Status.NOT_FOUND )
                           .entity(ErrorDto.builder()
                                                 .withMessage("No existe la coche con identificador " + id)
                                                 .build()
                                  )
                           .build();
        }
        return Response.ok()
                       .entity( optional.get() )
                       .build();
    }

    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response replaceCoche(@PathParam("id") String id, CocheDto cocheDto) throws AppException
    {
        Coche coche = mappers.toCoche.apply(id, cocheDto);
        Coche updatedCoche = updateCocheUsecase.execute(coche);
        return Response.ok()
                       .entity( updatedCoche )
                       .build();
    }


    @DELETE
    @Path("{id}")
    public Response deleteCocheById(@PathParam("id") String id) throws AppException
    {
        deleteCocheByIdUsecase.execute(id);
        return Response.noContent()
                       .build();
    }






}

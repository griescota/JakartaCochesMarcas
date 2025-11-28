package es.upsa.dasi.coches.adapters.input.rest;

import es.upsa.dasi.coches.application.dtos.ErrorDto;
import es.upsa.dasi.coches.application.dtos.MarcaDto;
import es.upsa.dasi.coches.application.mappers.Mappers;
import es.upsa.dasi.coches.application.usecases.marcas.*;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;

@Path("/marcas")
public class MarcasResource
{
    @Inject
    Mappers mappers;

    @Inject
    FindAllMarcaUsecase findAllMarcaUsecase;

    @Inject
    FindMarcaByIdUsecase findMarcaByIdUsecase;

    @Inject
    InsertMarcaUsecase insertMarcaUsecase;

    @Inject
    UpdateMarcaByIdUsecase updateMarcaByIdUsecase;

    @Inject
    DeleteMarcaByIdUsecase deleteMarcaByIdUsecase;


    @Context
    UriInfo uriInfo;







    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() throws AppException
    {
        return Response.ok()
                       .entity( findAllMarcaUsecase.execute()  )
                       .build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response insertMarca(MarcaDto marcaDto) throws AppException
    {
        Marca marca = mappers.mapToMarca.apply(marcaDto);
        Marca newMarca = insertMarcaUsecase.execute(marca);
        URI uri = uriInfo.getAbsolutePathBuilder()
                         .path("{id}")
                         .resolveTemplate("id", newMarca.id())
                         .build();
        return Response.created( uri )
                       .entity( newMarca )
                       .build();
    }


    @Path("{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("id") String id) throws AppException
    {
        return findMarcaByIdUsecase.execute(id)
                                     .map(marca -> Response.ok()
                                                             .entity( marca )
                                                             .build()
                                         )
                                     .orElse(  Response.status( Response.Status.NOT_FOUND )
                                                       .entity(ErrorDto.builder()
                                                                       .withMessage("No existe la marca con identificador " + id)
                                                                       .build()
                                                              )
                                                       .build()
                                            );
    }


    @Path("{id}")
    @PUT
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateMarca(@PathParam("id") String id, MarcaDto marcaDto) throws AppException
    {
        Marca marca = mappers.toMarca.apply(id, marcaDto);
        Marca updatedMarca = updateMarcaByIdUsecase.execute(marca);

        return Response.ok()
                       .entity( updatedMarca )
                       .build();
    }

    @Path("{id}")
    @DELETE
    public Response deleteMarca(@PathParam("id") String id) throws AppException
    {
        deleteMarcaByIdUsecase.execute(id);
        return Response.noContent()
                       .build();
    }


}



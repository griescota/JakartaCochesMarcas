package es.upsa.dasi.rest.input.dtos.providers;

import es.upsa.dasi.aplication.*;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RequestScoped
@Path("marcas")
public class MarcaResource {
    @Context
    UriInfo uriInfo;
    @Inject
    FindAllMarcaUseCase findAllMarcas;

    @Inject
    UpdateMarcaUseCase updateMarcaUseCase;
    @Inject
    FindMarcaByIdUseCase findMarcaByIdUseCase;



    @Inject
    InsertMarcaUseCase insertMarcaUseCase;


    @Inject
    DeleteMarcaByIdUseCase deleteMarcaByIdUseCase;


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response findAll() throws AppException {
        List<Marca> marcas = findAllMarcas.execute();
        return Response.ok()
                .entity(marcas )
                .build();
    }

    @Path("{id}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public  Response findMarcaById(@PathParam("id") String id) throws AppException
    {
        Optional<Marca> optional = findMarcaByIdUseCase.execute(id);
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
    public Response insertMarca(MarcaDto marcaDto) throws AppException
    {
        Marca marca = Marca.builder()
                .withNombre(marcaDto.getNombre())
                .withPais_origen(marcaDto.getPais_origen())
                .build();
        Marca newMarca = insertMarcaUseCase.execute(marca);

        URI newMarcaUri = uriInfo.getAbsolutePathBuilder()
                .path("/{id}")
                .resolveTemplate("id", newMarca.id())
                .build();


        return Response.created( newMarcaUri )
                .entity( newMarca )
                .build();
    }


    @PUT
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response replaceMarca (@PathParam("id") String id ,MarcaDto marcaDto) throws Exception {

        Marca marca = Marca.builder()
                .withId(id)
                .withNombre(marcaDto.getNombre())
                .withPais_origen(marcaDto.getPais_origen())


                .build();
       Marca updateMarca = updateMarcaUseCase.execute(marca);

        return Response.ok()
                .entity( updateMarca )
                .build();
    }

    @DELETE
    @Path("{id}")
    public Response deleteMarcaById(@PathParam("id") String id) throws AppException
    {
        deleteMarcaByIdUseCase.execute(id);
        return Response.noContent()
                .build();
    }

}
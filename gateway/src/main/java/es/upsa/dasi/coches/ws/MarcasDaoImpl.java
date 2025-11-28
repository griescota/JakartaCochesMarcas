package es.upsa.dasi.coches.ws;

import es.upsa.dasi.coches.adapters.output.daos.MarcasDao;
import es.upsa.dasi.coches.application.dtos.ErrorDto;
import es.upsa.dasi.coches.application.dtos.MarcaDto;
import es.upsa.dasi.coches.application.mappers.Mappers;
import es.upsa.dasi.coches.ws.utils.ResourcesUris;
import es.upsa.dasi.domain.entities.Marca;
import es.upsa.dasi.domain.excep.AppException;
import es.upsa.dasi.domain.excep.EntityNotFoundException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class MarcasDaoImpl implements MarcasDao
{
    @Inject
    Mappers mappers;

    @Override
    public List<Marca> findAll() throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_MARCAS)
                                      .path("/marcas")
                                      .request(MediaType.APPLICATION_JSON)
                                      .get();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK : List<Marca> data = response.readEntity(new GenericType<List<Marca>>() {});
                                          return data;

                default :                 ErrorDto error = response.readEntity(ErrorDto.class);
                                          throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public List<Marca> findMarcaByIds(Collection<String> ids) throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_MARCAS)
                                      .path("/marcas")
                                      .queryParam("ids", ids.stream().collect(Collectors.joining(",")))
                                      .request(MediaType.APPLICATION_JSON)
                                      .get();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK : List<Marca> data = response.readEntity(new GenericType<List<Marca>>() {});
                                          return data;

                default :                 ErrorDto error = response.readEntity(ErrorDto.class);
                                          throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public Optional<Marca> findMarcaById(String id) throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_MARCAS)
                                      .path("/marcas/{id}")
                                      .resolveTemplate("id", id)
                                      .request(MediaType.APPLICATION_JSON)
                                      .get();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK:        Marca data = response.readEntity( Marca.class );
                                                return Optional.of(data);

                case Response.Status.NOT_FOUND: return Optional.empty();

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public Marca insertMarca(Marca marca) throws AppException
    {
        MarcaDto marcaDto = mappers.mapToMarcaDto.apply(marca);
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_MARCAS)
                                      .path("/marcas")
                                      .request(MediaType.APPLICATION_JSON)
                                      .post( Entity.json(marcaDto) );
            switch ( response.getStatusInfo() )
            {
                case Response.Status.CREATED:   Marca data = response.readEntity( Marca.class );
                                                String location = response.getHeaderString(HttpHeaders.LOCATION);
                                                return data;

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public Marca updateMarca(Marca marca) throws AppException
    {
        MarcaDto marcaDto = mappers.mapToMarcaDto.apply(marca);
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_MARCAS)
                                      .path("/marcas/{id}")
                                      .resolveTemplate("id", marca.id())
                                      .request(MediaType.APPLICATION_JSON)
                                      .put( Entity.json(marcaDto) );
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK:        Marca data = response.readEntity( Marca.class );
                                                return data;

                case Response.Status.NOT_FOUND: ErrorDto errorNotFound = response.readEntity(ErrorDto.class);
                                                throw new EntityNotFoundException(errorNotFound.getMessage());

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public void deleteMarcaById(String id) throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_MARCAS)
                                      .path("/marcas/{id}")
                                      .resolveTemplate("id", id)
                                      .request(MediaType.APPLICATION_JSON)
                                      .delete();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.NO_CONTENT: return;

                case Response.Status.NOT_FOUND: ErrorDto errorNotFound = response.readEntity(ErrorDto.class);
                                                throw new EntityNotFoundException(errorNotFound.getMessage());

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }
}

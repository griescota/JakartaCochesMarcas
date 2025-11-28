package es.upsa.dasi.coches.ws;

import es.upsa.dasi.coches.adapters.output.daos.CochesDao;
import es.upsa.dasi.coches.application.dtos.CocheDto;
import es.upsa.dasi.coches.application.dtos.ErrorDto;
import es.upsa.dasi.coches.application.mappers.Mappers;
import es.upsa.dasi.coches.ws.utils.ResourcesUris;
import es.upsa.dasi.domain.entities.Coche;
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
public class CochesDaoImpl implements CochesDao
{
    @Inject
    Mappers mappers;

    @Override
    public List<Coche> findAll() throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_COCHES)
                                      .path("coches")
                                      .request(MediaType.APPLICATION_JSON)
                                      .get();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK : List<Coche> data = response.readEntity(new GenericType<List<Coche>>() {});
                                          return data;

                default :                 ErrorDto error = response.readEntity(ErrorDto.class);
                                          throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public List<Coche> findAll(Collection<String> ids) throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_COCHES)
                                      .path("coches")
                                      .queryParam("ids", ids.stream().collect(Collectors.joining(",")))
                                      .request(MediaType.APPLICATION_JSON)
                                      .get();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK : List<Coche> data = response.readEntity(new GenericType<List<Coche>>() {});
                                          return data;

                default :                 ErrorDto error = response.readEntity(ErrorDto.class);
                                          throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public Optional<Coche> findCocheById(String id) throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_COCHES)
                                      .path("coches/{id}")
                                      .resolveTemplate("id", id)
                                      .request(MediaType.APPLICATION_JSON)
                                      .get();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK:        Coche data = response.readEntity( Coche.class );
                                                return Optional.of(data);

                case Response.Status.NOT_FOUND: return Optional.empty();

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public Coche insertCoche(Coche coche) throws AppException
    {
        CocheDto cocheDto = mappers.mapToCocheDto.apply(coche);
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_COCHES)
                                      .path("coches")
                                      .request(MediaType.APPLICATION_JSON)
                                      .post( Entity.json(cocheDto) );
            switch ( response.getStatusInfo() )
            {
                case Response.Status.CREATED:   Coche data = response.readEntity( Coche.class );
                                                String location = response.getHeaderString(HttpHeaders.LOCATION);
                                                return data;

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public Coche updateCoche(Coche coche) throws AppException
    {
        CocheDto cocheDto = mappers.mapToCocheDto.apply(coche);
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_COCHES)
                                      .path("coches/{id}")
                                      .resolveTemplate("id", coche.id())
                                      .request(MediaType.APPLICATION_JSON)
                                      .put( Entity.json(cocheDto) );
            switch ( response.getStatusInfo() )
            {
                case Response.Status.OK:   Coche data = response.readEntity( Coche.class );
                                           return data;

                case Response.Status.NOT_FOUND: ErrorDto errorNotFound = response.readEntity(ErrorDto.class);
                                                throw new EntityNotFoundException(errorNotFound.getMessage());

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public void deleteCocheById(String id) throws AppException
    {
        try (Client client = ClientBuilder.newClient())
        {
            Response response = client.target(ResourcesUris.URI_COCHES)
                                      .path("coches/{id}")
                                      .resolveTemplate("id", id)
                                      .request(MediaType.APPLICATION_JSON)
                                      .delete();
            switch ( response.getStatusInfo() )
            {
                case Response.Status.NO_CONTENT: return;

                case Response.Status.NOT_FOUND: ErrorDto  errorNotFound = response.readEntity(ErrorDto.class);
                                                throw new EntityNotFoundException(errorNotFound.getMessage());

                default:                        ErrorDto error = response.readEntity(ErrorDto.class);
                                                throw new AppException( error.getMessage() );
            }
        }
    }
}

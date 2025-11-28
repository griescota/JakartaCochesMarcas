package es.upsa.dasi.coche.application;

import es.upsa.dasi.coche.application.mappers.Mappers;
import es.upsa.dasi.coche.resource.output.dao.Dao;
import es.upsa.dasi.domain.entities.Coche;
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

import java.util.List;

@ApplicationScoped
public class GatewayDao implements Dao
{
   // public static final String GATEWAY_URI = "http://localhost:8091";

   @Inject
   Mappers mappers;



        @Override
    public List<Coche> findCoche() throws AppException {

            try (Client client = ClientBuilder.newBuilder().build()) {
                Response response = client
                        .target("http://host.docker.internal:8091/coches")//remoto
                        .request(MediaType.APPLICATION_JSON)
                        .get();

                switch (response.getStatusInfo().toEnum()) {
                    case OK:
                        List<Coche> data = response.readEntity(new GenericType<List<Coche>>() {
                        });
                        return data;

                    default:
                        ErrorDto error = response.readEntity(ErrorDto.class);
                        throw new AppException(error.getMessage());
                }
            }
        }





    @Override
    public Coche findCocheById(String idCoche) throws AppException {
        try (Client client = ClientBuilder.newBuilder().build()) {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/coches/{idCoche}")//id
                    .resolveTemplate("idCoche", idCoche)
                    .request(MediaType.APPLICATION_JSON)
                    .get();
            switch (response.getStatusInfo().toEnum()) {
                case OK:
                    Coche data = response.readEntity(Coche.class);
                    return data;

                case NOT_FOUND:
                    ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException(notFoundError.getMessage());

                default:
                    ErrorDto error = response.readEntity(ErrorDto.class);
                    throw new AppException(error.getMessage());
            }
        }
    }


    @Override
    public Coche updateCoche(Coche coche) throws AppException {
        try (Client client = ClientBuilder.newBuilder().build())
        {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/coches/{idCoche}")
                    .resolveTemplate("idCoche", coche.id())
                    .request(MediaType.APPLICATION_JSON)
                    .put( Entity.json( mappers.toCocheDto(coche)) );

            switch ( response.getStatusInfo().toEnum() )
            {
                case OK: Coche data = response.readEntity( Coche.class );
                    return data;

                case NOT_FOUND: ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException( notFoundError.getMessage() );

                default:        ErrorDto error = response.readEntity( ErrorDto.class );
                    throw new AppException( error.getMessage() );
            }

        }
    }



    @Override
    public Coche inserCoche(Coche coche) throws AppException {

        try (Client client = ClientBuilder.newBuilder().build())
        {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/coches")
                    .request(MediaType.APPLICATION_JSON)
                    .post( Entity.json( mappers.toCocheDto(coche) ) );

            switch ( response.getStatusInfo().toEnum() )
            {
                case CREATED: Coche data = response.readEntity( Coche.class );
                    String location = response.getHeaderString(HttpHeaders.LOCATION);
                    return data;

                case NOT_FOUND: ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException( notFoundError.getMessage() );

                default:        ErrorDto error = response.readEntity( ErrorDto.class );
                    throw new AppException( error.getMessage() );
            }

        }
    }

    @Override
    public void deleteCocheById(String idCoche) throws AppException {
        try (Client client = ClientBuilder.newBuilder().build())
        {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/coches/{idCoche}")
                    .resolveTemplate("idCoche", idCoche)
                    .request(MediaType.APPLICATION_JSON)
                    .delete();
            switch ( response.getStatusInfo().toEnum() )
            {
                case NO_CONTENT: return;

                case NOT_FOUND: ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException( notFoundError.getMessage() );

                default:        ErrorDto error = response.readEntity( ErrorDto.class );
                    throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public List<Marca> findMarca() throws AppException {
        try(Client client = ClientBuilder.newBuilder().build()){
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/marcas")
                    .request(MediaType.APPLICATION_JSON)
                    .get();
            switch ( response.getStatusInfo().toEnum() )
            {
                case OK : List<Marca> data = response.readEntity( new GenericType< List<Marca> >(){} );
                    return data;

                default:  ErrorDto error = response.readEntity( ErrorDto.class );
                    throw new AppException( error.getMessage() );
            }
        }
    }

    @Override
    public Marca findMarcaById(String idMarca) throws AppException {
        try (Client client = ClientBuilder.newBuilder().build()) {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/marcas/{idMarca}")
                    .resolveTemplate("idMarca", idMarca)
                    .request(MediaType.APPLICATION_JSON)
                    .get();
            switch (response.getStatusInfo().toEnum()) {
                case OK:
                    Marca data = response.readEntity(Marca.class);
                    return data;

                case NOT_FOUND:
                    ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException(notFoundError.getMessage());

                default:
                    ErrorDto error = response.readEntity(ErrorDto.class);
                    throw new AppException(error.getMessage());
            }
        }
    }


    @Override
    public Marca updateMarca(Marca marca) throws AppException {
        try (Client client = ClientBuilder.newBuilder().build())
        {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/marcas/{idMarca}")
                    .resolveTemplate("idMarca", marca.id())
                    .request(MediaType.APPLICATION_JSON)
                    .put( Entity.json( mappers.toMarcaDto(marca)) );

            switch ( response.getStatusInfo().toEnum() )
            {
                case OK: Marca data = response.readEntity( Marca.class );
                    return data;

                case NOT_FOUND: ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException( notFoundError.getMessage() );

                default:        ErrorDto error = response.readEntity( ErrorDto.class );
                    throw new AppException( error.getMessage() );
            }

        }
    }



    @Override
    public Marca inserMarca(Marca marca) throws AppException {

        try (Client client = ClientBuilder.newBuilder().build())
        {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/marcas")
                    .request(MediaType.APPLICATION_JSON)
                    .post( Entity.json( mappers.toMarcaDto(marca))  );

            switch ( response.getStatusInfo().toEnum() )
            {
                case CREATED: Marca data = response.readEntity( Marca.class );
                    String location = response.getHeaderString(HttpHeaders.LOCATION);
                    return data;

                case NOT_FOUND: ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException( notFoundError.getMessage() );

                default:        ErrorDto error = response.readEntity( ErrorDto.class );
                    throw new AppException( error.getMessage() );
            }

        }
    }

    @Override
    public void deleteMarcaById(String idMarca) throws AppException {
        try (Client client = ClientBuilder.newBuilder().build())
        {
            Response response = client.target("http://host.docker.internal:8091")
                    .path("/marcas/{idMarca}")
                    .resolveTemplate("idMarca", idMarca)
                    .request(MediaType.APPLICATION_JSON)
                    .delete();
            switch ( response.getStatusInfo().toEnum() )
            {
                case NO_CONTENT: return;

                case NOT_FOUND: ErrorDto notFoundError = response.readEntity(ErrorDto.class);
                    throw new EntityNotFoundException( notFoundError.getMessage() );

                default:        ErrorDto error = response.readEntity( ErrorDto.class );
                    throw new AppException( error.getMessage() );
            }
        }

    }
}

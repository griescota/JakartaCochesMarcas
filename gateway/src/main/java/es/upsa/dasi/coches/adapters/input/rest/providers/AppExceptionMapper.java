package es.upsa.dasi.coches.adapters.input.rest.providers;

import es.upsa.dasi.coches.application.dtos.ErrorDto;
import es.upsa.dasi.domain.excep.AppException;
import es.upsa.dasi.domain.excep.EntityNotFoundException;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
@Produces(MediaType.APPLICATION_JSON)
public class AppExceptionMapper implements ExceptionMapper<AppException>
{
    @Override
    public Response toResponse(AppException exception)
    {
        ErrorDto errorDto = ErrorDto.builder()
                                    .withMessage(exception.getMessage())
                                    .build();
        return switch (exception)
               {
                    case EntityNotFoundException enfe -> Response.status(Response.Status.NOT_FOUND)
                                                                 .entity(errorDto)
                                                                 .build();

                    default                           -> Response.serverError()
                                                                 .entity(errorDto)
                                                                 .entity( ErrorDto.builder()
                                                                                  .withMessage( exception.getMessage() )
                                                                                  .build()
                                                                        )
                                                                 .build();
               };
    }
}

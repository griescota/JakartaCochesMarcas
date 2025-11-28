package upsa.dasi.es.adapter.rest.input.dtos.providers;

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
        ExceptionDto exceptionDto = ExceptionDto.builder()
                .withMessage(exception.getMessage())
                .build();
        if (exception instanceof EntityNotFoundException enfe)
        {
            return Response.status( Response.Status.NOT_FOUND )
                    .entity( exceptionDto )
                    .build();
        }
        return Response.serverError()
                .entity( exceptionDto )
                .build();

    }
}

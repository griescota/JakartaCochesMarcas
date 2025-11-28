package es.upsa.dasi.domain.excep;

public class EntityNotFoundException extends AppException{
    public EntityNotFoundException(String message) {
        super(message);
    }
}
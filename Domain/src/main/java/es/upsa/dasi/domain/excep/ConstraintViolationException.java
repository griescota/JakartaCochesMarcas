package es.upsa.dasi.domain.excep;

public class ConstraintViolationException extends AppException{
    public ConstraintViolationException(String message) {
        super(message);
    }
}

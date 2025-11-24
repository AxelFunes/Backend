package utn.backend.solicitudes.exception;

public class EntityExistsException extends RuntimeException {

    public Class clazz;

    public EntityExistsException(String message, Class clazz) {
        super(message);
        this.clazz = clazz;
    }
}

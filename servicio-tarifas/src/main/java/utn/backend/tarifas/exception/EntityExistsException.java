package utn.backend.tarifas.exception;

public class EntityExistsException extends RuntimeException {

    public Class clazz;

    public EntityExistsException(String message, Class clazz) {
        super(message);
        this.clazz = clazz;
    }
}

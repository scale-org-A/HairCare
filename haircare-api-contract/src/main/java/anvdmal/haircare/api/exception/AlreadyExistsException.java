package anvdmal.haircare.api.exception;

public class AlreadyExistsException extends RuntimeException {
    public AlreadyExistsException(String resource, String message) {
        super(resource + " already exists: " + message);
    }
}
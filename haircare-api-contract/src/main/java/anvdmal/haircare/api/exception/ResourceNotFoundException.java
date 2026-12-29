package anvdmal.haircare.api.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource, Object id) {
        super(resource + " with id=" + id + " not found");
    }

    public ResourceNotFoundException(String resource) {
        super(resource + " not found");
    }
}
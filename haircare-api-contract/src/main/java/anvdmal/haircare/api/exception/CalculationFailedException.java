package anvdmal.haircare.api.exception;

public class CalculationFailedException extends RuntimeException {
    public CalculationFailedException(String message, Throwable cause) {
        super(message, cause);
    }
}


package dev.davletshin.coreservice.domain.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(
            final String message
    ) {
        super(message);
    }
}

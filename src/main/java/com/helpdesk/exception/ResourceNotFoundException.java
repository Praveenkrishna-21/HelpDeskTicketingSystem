package com.helpdesk.exception;

/**
 * Custom exception thrown when a requested resource (e.g., ticket) is not found.
 * This extends RuntimeException, making it an unchecked exception.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructor with a custom message.
     * @param message The error message to display.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

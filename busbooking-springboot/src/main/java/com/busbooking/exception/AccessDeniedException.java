package com.busbooking.exception;

/**
 * Thrown when a user tries to access a resource they don't have permission for.
 */
public class AccessDeniedException extends RuntimeException {
    public AccessDeniedException(String message) {
        super(message);
    }
}

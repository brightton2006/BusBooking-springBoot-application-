package com.busbooking.exception;

/**
 * Thrown when a user tries to register with an existing username.
 */
public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String username) {
        super("User already exists: " + username);
    }
}

package com.busbooking.exception;

/**
 * Thrown when admin tries to add a bus that already exists.
 */
public class DuplicateBusException extends RuntimeException {
    public DuplicateBusException(String busId) {
        super("Bus already exists: " + busId);
    }
}

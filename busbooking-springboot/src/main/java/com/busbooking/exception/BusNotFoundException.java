package com.busbooking.exception;

/**
 * Thrown when a bus is not found.
 */
public class BusNotFoundException extends RuntimeException {
    public BusNotFoundException(String busId) {
        super("Bus not found: " + busId);
    }
}

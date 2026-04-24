package com.busbooking.exception;

/**
 * Thrown when a requested seat is already booked or invalid.
 */
public class SeatNotAvailableException extends RuntimeException {
    public SeatNotAvailableException(int seat) {
        super("Seat not available: " + seat);
    }
}

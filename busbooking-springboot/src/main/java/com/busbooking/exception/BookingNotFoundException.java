package com.busbooking.exception;

/**
 * Thrown when a booking is not found or already cancelled.
 */
public class BookingNotFoundException extends RuntimeException {
    public BookingNotFoundException(String bookingId) {
        super("Booking not found or already cancelled: " + bookingId);
    }
}

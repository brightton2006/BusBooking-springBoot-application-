package com.busbooking.utils;

/**
 * Validator utility - all original validation logic preserved from original Validator.java.
 */
public class Validator {

    // Validate Username (letters + numbers, min 3 chars)
    public static boolean isValidUsername(String username) {
        if (username == null) return false;
        username = username.trim();
        return username.matches("^[a-zA-Z0-9]{3,}$");
    }

    // Validate Password (min 4 chars)
    public static boolean isValidPassword(String password) {
        if (password == null) return false;
        password = password.trim();
        return password.length() >= 4;
    }

    // Validate Bus ID (BUS101 format)
    public static boolean isValidBusId(String busId) {
        if (busId == null) return false;
        busId = busId.trim().toUpperCase();
        return busId.matches("^BUS\\d+$");
    }

    // Validate Seat Number
    public static boolean isValidSeatNumber(int seat, int maxSeats) {
        return seat > 0 && seat <= maxSeats;
    }

    // Validate Amount
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // Check Empty String
    public static boolean isNotEmpty(String input) {
        return input != null && !input.trim().isEmpty();
    }

    // Safe Integer Parsing
    public static int parseIntSafe(String input) {
        if (input == null) return -1;
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Safe Double Parsing
    public static double parseDoubleSafe(String input) {
        if (input == null) return -1;
        try {
            return Double.parseDouble(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Validate Booking ID (B + digits format)
    public static boolean isValidBookingId(String bookingId) {
        if (bookingId == null) return false;
        bookingId = bookingId.trim().toUpperCase();
        return bookingId.matches("^B\\d+$");
    }
}

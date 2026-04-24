package com.busbooking.controller;

import com.busbooking.models.Booking;
import com.busbooking.services.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * BookingController - REST endpoints for booking operations.
 * Mirrors original BookingService + MainApp user menu logic.
 */
@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    /**
     * GET /api/bookings
     * Admin: View all bookings - same as original viewAllBookings()
     */
    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.viewAllBookings());
    }

    /**
     * GET /api/bookings/user/{username}
     * User: View own bookings - same as original viewUserBookings()
     */
    @GetMapping("/user/{username}")
    public ResponseEntity<List<Booking>> getUserBookings(@PathVariable String username) {
        return ResponseEntity.ok(bookingService.viewUserBookings(username));
    }

    /**
     * GET /api/bookings/seats/{busId}
     * View available/booked seats - same as original showAvailableSeats()
     */
    @GetMapping("/seats/{busId}")
    public ResponseEntity<Map<Integer, String>> getAvailableSeats(@PathVariable String busId) {
        return ResponseEntity.ok(bookingService.getAvailableSeats(busId));
    }

    /**
     * POST /api/bookings
     * User: Book multiple seats - same as original bookMultipleSeats()
     * Body: { "username": "...", "busId": "BUS101", "seats": [1, 2], "pricePerSeat": 500 }
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> bookSeats(@RequestBody Map<String, Object> body) {
        String username     = (String) body.get("username");
        String busId        = (String) body.get("busId");
        double pricePerSeat = Double.parseDouble(body.get("pricePerSeat").toString());

        @SuppressWarnings("unchecked")
        List<Integer> seats = (List<Integer>) body.get("seats");

        List<Booking> booked = bookingService.bookMultipleSeats(username, busId, seats, pricePerSeat);

        double total = booked.size() * pricePerSeat;

        return ResponseEntity.ok(Map.of(
                "success",      true,
                "message",      "All seats booked successfully!",
                "totalAmount",  total,
                "bookings",     booked
        ));
    }

    /**
     * PUT /api/bookings/cancel/{bookingId}
     * User: Cancel a booking - same as original cancelTicket()
     */
    @PutMapping("/cancel/{bookingId}")
    public ResponseEntity<Map<String, Object>> cancelBooking(@PathVariable String bookingId) {
        Booking cancelled = bookingService.cancelTicket(bookingId);

        return ResponseEntity.ok(Map.of(
                "success", true,
                "message", "Booking cancelled!",
                "booking", cancelled
        ));
    }
}

package com.busbooking.services;

import com.busbooking.exception.BookingNotFoundException;
import com.busbooking.exception.BusNotFoundException;
import com.busbooking.exception.SeatNotAvailableException;
import com.busbooking.models.Booking;
import com.busbooking.models.Bus;
import com.busbooking.repository.BookingRepository;
import com.busbooking.repository.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * BookingService - all original logic from BookingService.java preserved.
 * Now uses JPA (SQLite) instead of FileUtil (bookings.txt).
 */
@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private BusRepository busRepository;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private RefundService refundService;

    /**
     * Generate Booking ID - same as original generateBookingId()
     */
    private String generateBookingId(int seat) {
        return "B" + System.currentTimeMillis() + seat;
    }

    /**
     * Book Multiple Seats - same logic as original bookMultipleSeats().
     * Validates bus exists, checks for already-booked seats, books all, then triggers payment.
     */
    @Transactional
    public List<Booking> bookMultipleSeats(String username, String busId, List<Integer> seats, double pricePerSeat) {

        Bus bus = busRepository.findByBusIdIgnoreCase(busId)
                .orElseThrow(() -> new BusNotFoundException(busId));

        // Get already booked seats - same logic as original
        List<Booking> existing = bookingRepository.findByBusIdAndStatus(busId, "BOOKED");
        Set<Integer> bookedSeats = new HashSet<>();
        for (Booking b : existing) {
            bookedSeats.add(b.getSeatNumber());
        }

        // Validate all seats first - same logic as original
        for (int seat : seats) {
            if (seat <= 0 || seat > bus.getSeats()) {
                throw new IllegalArgumentException("Invalid seat: " + seat);
            }
            if (bookedSeats.contains(seat)) {
                throw new SeatNotAvailableException(seat);
            }
        }

        // Book all seats - same logic as original
        List<Booking> booked = new ArrayList<>();
        double totalAmount = 0;

        for (int seat : seats) {
            String bookingId = generateBookingId(seat);
            Booking booking = new Booking(bookingId, username, busId, seat, pricePerSeat, "BOOKED");
            bookingRepository.save(booking);
            booked.add(booking);
            totalAmount += pricePerSeat;
        }

        // Trigger payment - same as original
        paymentService.pay(totalAmount);

        return booked;
    }

    /**
     * View User Bookings - same as original viewUserBookings()
     */
    public List<Booking> viewUserBookings(String username) {
        return bookingRepository.findByUsername(username);
    }

    /**
     * Cancel Ticket - same logic as original cancelTicket().
     * Finds booking, sets CANCELLED, triggers refund.
     */
    @Transactional
    public Booking cancelTicket(String bookingId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFoundException(bookingId));

        if (!booking.getStatus().equals("BOOKED")) {
            throw new BookingNotFoundException(bookingId);
        }

        // Cancel and save - same as original
        booking.setStatus("CANCELLED");
        bookingRepository.save(booking);

        // Refund - same as original
        refundService.refund(booking.getAmount());

        return booking;
    }

    /**
     * View All Bookings (Admin) - same as original viewAllBookings()
     */
    public List<Booking> viewAllBookings() {
        return bookingRepository.findAll();
    }

    /**
     * Show Available Seats - same logic as original showAvailableSeats().
     * Returns a map of seat number → available/booked status.
     */
    public Map<Integer, String> getAvailableSeats(String busId) {

        Bus bus = busRepository.findByBusIdIgnoreCase(busId)
                .orElseThrow(() -> new BusNotFoundException(busId));

        List<Booking> bookedList = bookingRepository.findByBusIdAndStatus(busId, "BOOKED");
        Set<Integer> bookedSeats = new HashSet<>();
        for (Booking b : bookedList) {
            bookedSeats.add(b.getSeatNumber());
        }

        // Build seat layout - same as original (X = booked, number = available)
        Map<Integer, String> seatLayout = new LinkedHashMap<>();
        for (int i = 1; i <= bus.getSeats(); i++) {
            seatLayout.put(i, bookedSeats.contains(i) ? "BOOKED" : "AVAILABLE");
        }

        return seatLayout;
    }
}

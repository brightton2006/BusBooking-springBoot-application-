package com.busbooking.repository;

import com.busbooking.models.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JPA Repository for Booking entity.
 * Replaces flat file read/write in FileUtil for bookings.txt
 */
@Repository
public interface BookingRepository extends JpaRepository<Booking, String> {

    // Get all bookings for a user (same as original viewUserBookings)
    List<Booking> findByUsername(String username);

    // Get booked seats for a bus (same as original showAvailableSeats)
    List<Booking> findByBusIdAndStatus(String busId, String status);

    // Get all bookings for a bus
    List<Booking> findByBusId(String busId);
}

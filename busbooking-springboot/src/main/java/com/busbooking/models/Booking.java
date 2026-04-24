package com.busbooking.models;

import jakarta.persistence.*;

/**
 * Booking entity - mapped to SQLite via JPA.
 * Same fields and logic as original Booking.java.
 */
@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @Column(nullable = false, unique = true)
    private String bookingId;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String busId;

    @Column(nullable = false)
    private int seatNumber;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private String status; // BOOKED / CANCELLED

    // JPA required no-arg constructor
    public Booking() {}

    public Booking(String bookingId, String username, String busId, int seatNumber, double amount, String status) {
        this.bookingId  = bookingId;
        this.username   = username;
        this.busId      = busId;
        this.seatNumber = seatNumber;
        this.amount     = amount;
        this.status     = status;
    }

    // Getters
    public String getBookingId()  { return bookingId; }
    public String getUsername()   { return username; }
    public String getBusId()      { return busId; }
    public int    getSeatNumber() { return seatNumber; }
    public double getAmount()     { return amount; }
    public String getStatus()     { return status; }

    // Setter for status (for cancel/refund - same as original)
    public void setStatus(String status) { this.status = status; }

    // Setters
    public void setBookingId(String bookingId)   { this.bookingId = bookingId; }
    public void setUsername(String username)     { this.username = username; }
    public void setBusId(String busId)           { this.busId = busId; }
    public void setSeatNumber(int seatNumber)    { this.seatNumber = seatNumber; }
    public void setAmount(double amount)         { this.amount = amount; }
}

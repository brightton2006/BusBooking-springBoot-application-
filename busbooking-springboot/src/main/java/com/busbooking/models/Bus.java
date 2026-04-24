package com.busbooking.models;

import jakarta.persistence.*;

/**
 * Bus entity - mapped to SQLite via JPA.
 * Same fields as original Bus.java.
 */
@Entity
@Table(name = "buses")
public class Bus {

    @Id
    @Column(nullable = false, unique = true)
    private String busId;

    @Column(nullable = false)
    private int seats;

    // JPA required no-arg constructor
    public Bus() {}

    public Bus(String busId, int seats) {
        this.busId = busId;
        this.seats = seats;
    }

    // Getters
    public String getBusId() { return busId; }
    public int getSeats()    { return seats; }

    // Setters
    public void setBusId(String busId) { this.busId = busId; }
    public void setSeats(int seats)    { this.seats = seats; }
}

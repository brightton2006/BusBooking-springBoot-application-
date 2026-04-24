package com.busbooking.models;

import com.busbooking.abstractclass.Person;
import jakarta.persistence.*;

/**
 * User entity - extends Person (abstract class preserved from original).
 * Now mapped to SQLite via JPA instead of flat file.
 */
@Entity
@Table(name = "users")
public class User extends Person {

    @Id
    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role;

    // JPA required no-arg constructor
    public User() {
        super("");
    }

    public User(String username, String password, String role) {
        super(username);
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }

    // Setters
    public void setUsername(String username) {
        this.username = username;
        super.username = username;
    }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }

    @Override
    public void displayRole() {
        System.out.println("Role: " + role);
    }
}

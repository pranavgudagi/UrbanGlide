package com.urbanglide.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

/**
 * Account - Abstract base class (from Class Diagram)
 * 
 * SOLID: Liskov Substitution Principle - User and Driver extend Account
 * GRASP: Information Expert - Account knows its own profile data
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String phoneNumber;

    @Column(nullable = false)
    private Double rating = 0.0;

    @Column(nullable = false)
    private String email;

    @JsonIgnore
    @Column(nullable = false)
    private String password;

    public Account() {}

    public Account(String id, String name, String phoneNumber, Double rating, String email, String password) {
        this.id = id;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.rating = rating;
        this.email = email;
        this.password = password;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    /**
     * Update profile information
     * GRASP: Information Expert - Account manages its own data
     */
    public void updateProfile(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public void updateRating(double newScore, int totalRatings) {
        if (totalRatings == 0) {
            this.rating = newScore;
        } else {
            this.rating = ((this.rating * totalRatings) + newScore) / (totalRatings + 1);
        }
    }
}

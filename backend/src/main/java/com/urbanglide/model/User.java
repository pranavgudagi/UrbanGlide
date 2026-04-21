package com.urbanglide.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * User Entity - Extends Account (from Class Diagram)
 * 
 * SOLID: Liskov Substitution - Can be used wherever Account is expected
 * GRASP: Information Expert - User knows its ride history
 */
@Entity
@Table(name = "app_user")
public class User extends Account {

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Ride> rideHistory = new ArrayList<>();

    public User() {}

    public User(String name, String phoneNumber, String email, String password) {
        super();
        setName(name);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        setPassword(password);
        setRating(0.0);
    }

    public List<Ride> getRideHistory() { return rideHistory; }
    public void setRideHistory(List<Ride> rideHistory) { this.rideHistory = rideHistory; }

    /**
     * Request a ride to a destination
     * GRASP: Creator - User initiates ride creation
     */
    public Ride requestRide(String pickupLocation, String destination) {
        Ride ride = new Ride();
        ride.setPickupLocation(pickupLocation);
        ride.setDestination(destination);
        ride.setUser(this);
        ride.setStatus(com.urbanglide.model.enums.RideStatus.RIDE_REQUESTED);
        return ride;
    }
}

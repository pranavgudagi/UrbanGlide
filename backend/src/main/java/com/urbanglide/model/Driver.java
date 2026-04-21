package com.urbanglide.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.urbanglide.model.enums.RideStatus;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Driver Entity - Extends Account (from Class Diagram)
 * 
 * SOLID: Liskov Substitution - Can substitute for Account
 * SOLID: Single Responsibility - Only handles driver-specific logic
 * GRASP: Information Expert - Driver knows its availability and vehicle
 */
@Entity
@Table(name = "driver")
public class Driver extends Account {

    @Column(nullable = false)
    private String licenseNumber;

    @Column(nullable = false)
    private Boolean isAvailable = true;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @Column
    private Double currentLatitude;

    @Column
    private Double currentLongitude;

    @JsonIgnore
    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Ride> assignedRides = new ArrayList<>();

    public Driver() {}

    public Driver(String name, String phoneNumber, String email, String password, String licenseNumber) {
        super();
        setName(name);
        setPhoneNumber(phoneNumber);
        setEmail(email);
        setPassword(password);
        setRating(0.0);
        this.licenseNumber = licenseNumber;
        this.isAvailable = true;
    }

    // Getters and Setters
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean isAvailable) { this.isAvailable = isAvailable; }
    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
    public Double getCurrentLatitude() { return currentLatitude; }
    public void setCurrentLatitude(Double currentLatitude) { this.currentLatitude = currentLatitude; }
    public Double getCurrentLongitude() { return currentLongitude; }
    public void setCurrentLongitude(Double currentLongitude) { this.currentLongitude = currentLongitude; }
    public List<Ride> getAssignedRides() { return assignedRides; }
    public void setAssignedRides(List<Ride> assignedRides) { this.assignedRides = assignedRides; }

    /**
     * Accept a ride request
     * GRASP: Information Expert - Driver manages its own acceptance logic
     */
    public boolean acceptRide(Ride ride) {
        if (this.isAvailable) {
            ride.setDriver(this);
            ride.setStatus(RideStatus.DRIVER_ASSIGNED);
            this.isAvailable = false;
            return true;
        }
        return false;
    }

    public void startRide(Ride ride) {
        ride.setStatus(RideStatus.RIDE_STARTED);
        ride.setStartTime(java.time.LocalDateTime.now());
    }

    public void endRide(Ride ride) {
        ride.setStatus(RideStatus.RIDE_COMPLETED);
        ride.setEndTime(java.time.LocalDateTime.now());
        this.isAvailable = true;
    }
}

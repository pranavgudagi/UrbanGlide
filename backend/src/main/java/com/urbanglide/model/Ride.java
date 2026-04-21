package com.urbanglide.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.urbanglide.model.enums.RideStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Ride Entity (from Class Diagram)
 * 
 * SOLID: Single Responsibility - Ride manages its own state transitions
 * GRASP: Information Expert - Ride knows its status, distance, fare
 * Creational: Builder Pattern - Complex object construction
 */
@Entity
@Table(name = "ride")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String rideId;

    @Column(nullable = false)
    private String pickupLocation;

    @Column(nullable = false)
    private String destination;

    @Column
    private Double distance;

    @Column
    private LocalDateTime startTime;

    @Column
    private LocalDateTime endTime;

    @Column
    private Double totalFare;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RideStatus status = RideStatus.RIDE_REQUESTED;

    @Column
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column
    private Double pickupLatitude;

    @Column
    private Double pickupLongitude;

    @Column
    private Double destLatitude;

    @Column
    private Double destLongitude;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "driver_id")
    private Driver driver;

    public Ride() {}

    // Getters and Setters
    public String getRideId() { return rideId; }
    public void setRideId(String rideId) { this.rideId = rideId; }
    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public Double getTotalFare() { return totalFare; }
    public void setTotalFare(Double totalFare) { this.totalFare = totalFare; }
    public RideStatus getStatus() { return status; }
    public void setStatus(RideStatus status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public Double getPickupLatitude() { return pickupLatitude; }
    public void setPickupLatitude(Double pickupLatitude) { this.pickupLatitude = pickupLatitude; }
    public Double getPickupLongitude() { return pickupLongitude; }
    public void setPickupLongitude(Double pickupLongitude) { this.pickupLongitude = pickupLongitude; }
    public Double getDestLatitude() { return destLatitude; }
    public void setDestLatitude(Double destLatitude) { this.destLatitude = destLatitude; }
    public Double getDestLongitude() { return destLongitude; }
    public void setDestLongitude(Double destLongitude) { this.destLongitude = destLongitude; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }

    /**
     * Update ride status - follows the State Diagram transitions
     */
    public void updateStatus(RideStatus newStatus) {
        this.status = newStatus;
    }

    public long getDurationMinutes() {
        if (startTime != null && endTime != null) {
            return java.time.Duration.between(startTime, endTime).toMinutes();
        }
        return 0;
    }

    // ============================================
    // Builder Pattern (Creational Design Pattern)
    // ============================================
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String pickupLocation;
        private String destination;
        private Double distance;
        private User user;
        private Driver driver;
        private Double pickupLatitude;
        private Double pickupLongitude;
        private Double destLatitude;
        private Double destLongitude;

        public Builder pickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; return this; }
        public Builder destination(String destination) { this.destination = destination; return this; }
        public Builder distance(Double distance) { this.distance = distance; return this; }
        public Builder user(User user) { this.user = user; return this; }
        public Builder driver(Driver driver) { this.driver = driver; return this; }
        public Builder pickupCoordinates(Double lat, Double lng) { this.pickupLatitude = lat; this.pickupLongitude = lng; return this; }
        public Builder destCoordinates(Double lat, Double lng) { this.destLatitude = lat; this.destLongitude = lng; return this; }

        public Ride build() {
            Ride ride = new Ride();
            ride.setPickupLocation(this.pickupLocation);
            ride.setDestination(this.destination);
            ride.setDistance(this.distance);
            ride.setUser(this.user);
            ride.setDriver(this.driver);
            ride.setPickupLatitude(this.pickupLatitude);
            ride.setPickupLongitude(this.pickupLongitude);
            ride.setDestLatitude(this.destLatitude);
            ride.setDestLongitude(this.destLongitude);
            ride.setStatus(RideStatus.RIDE_REQUESTED);
            ride.setCreatedAt(LocalDateTime.now());
            return ride;
        }
    }
}

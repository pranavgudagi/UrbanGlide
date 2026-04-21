package com.urbanglide.factory;

import com.urbanglide.model.Ride;
import com.urbanglide.model.User;
import com.urbanglide.model.enums.RideStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * RideFactory - Factory Pattern (Creational Design Pattern)
 * 
 * GRASP: Creator - RideFactory is responsible for creating Ride instances
 * Creational: Factory Pattern - Centralizes object creation logic
 * SOLID: Single Responsibility - Only handles Ride object creation
 */
@Component
public class RideFactory {

    /**
     * Create a new ride request
     */
    public Ride createRide(User user, String pickupLocation, String destination) {
        return Ride.builder()
                .user(user)
                .pickupLocation(pickupLocation)
                .destination(destination)
                .build();
    }

    /**
     * Create a ride with distance estimate
     */
    public Ride createRideWithDistance(User user, String pickupLocation, 
                                       String destination, double distance) {
        return Ride.builder()
                .user(user)
                .pickupLocation(pickupLocation)
                .destination(destination)
                .distance(distance)
                .build();
    }

    /**
     * Create a ride with full coordinates
     */
    public Ride createRideWithCoordinates(User user, String pickupLocation, String destination,
                                           Double pickupLat, Double pickupLng,
                                           Double destLat, Double destLng) {
        return Ride.builder()
                .user(user)
                .pickupLocation(pickupLocation)
                .destination(destination)
                .pickupCoordinates(pickupLat, pickupLng)
                .destCoordinates(destLat, destLng)
                .build();
    }
}

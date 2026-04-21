package com.urbanglide.facade;

import com.urbanglide.dto.RideRequestDTO;
import com.urbanglide.dto.RideResponseDTO;
import com.urbanglide.model.*;
import com.urbanglide.model.enums.RideStatus;
import com.urbanglide.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * RideManager - Facade Pattern (Structural Design Pattern) & from Class Diagram
 * 
 * Structural: Facade Pattern - Provides unified interface for the ride subsystem
 * GRASP: Controller - Main coordinator for ride-related use cases
 * GRASP: Low Coupling - Clients interact with RideManager instead of individual services
 */
@Component
public class RideManager {

    private static final Logger log = Logger.getLogger(RideManager.class.getName());
    private final RideService rideService;
    private final UserService userService;
    private final DriverService driverService;
    private final RatingService ratingService;

    @Autowired
    public RideManager(RideService rideService, UserService userService,
                       DriverService driverService, RatingService ratingService) {
        this.rideService = rideService;
        this.userService = userService;
        this.driverService = driverService;
        this.ratingService = ratingService;
    }

    public RideResponseDTO requestRide(RideRequestDTO dto) {
        log.info("=== Ride Request Workflow Started ===");
        User user = userService.getUserById(dto.getUserId());
        Ride ride = rideService.createRide(user, dto);
        List<Driver> nearbyDrivers = driverService.findNearbyDrivers();
        if (!nearbyDrivers.isEmpty()) {
            Driver driver = nearbyDrivers.get(0);
            ride = rideService.assignDriver(ride.getRideId(), driver);
        }
        return rideService.toResponseDTO(ride);
    }

    public RideResponseDTO acceptRide(String rideId, String driverId) {
        Driver driver = driverService.getDriverById(driverId);
        Ride ride = rideService.assignDriver(rideId, driver);
        return rideService.toResponseDTO(ride);
    }

    public RideResponseDTO startRide(String rideId, String driverId) {
        Driver driver = driverService.getDriverById(driverId);
        Ride ride = rideService.startRide(rideId, driver);
        return rideService.toResponseDTO(ride);
    }

    public RideResponseDTO endRide(String rideId, String driverId, double distance) {
        Driver driver = driverService.getDriverById(driverId);
        Ride ride = rideService.endRide(rideId, driver, distance);
        return rideService.toResponseDTO(ride);
    }

    public RideResponseDTO processPayment(String rideId) {
        Ride ride = rideService.processPayment(rideId);
        if (ride.getStatus() == RideStatus.PAYMENT_SUCCESSFUL) {
            ride = rideService.closeRide(rideId);
        }
        return rideService.toResponseDTO(ride);
    }

    public RideResponseDTO cancelRide(String rideId) {
        Ride ride = rideService.cancelRide(rideId);
        return rideService.toResponseDTO(ride);
    }

    public void submitRating(String rideId, String reviewerId, String revieweeId,
                              int score, String comments) {
        Ride ride = rideService.getRideById(rideId);
        Account reviewer;
        Account reviewee;
        try { reviewer = userService.getUserById(reviewerId); }
        catch (Exception e) { reviewer = driverService.getDriverById(reviewerId); }
        try { reviewee = userService.getUserById(revieweeId); }
        catch (Exception e) { reviewee = driverService.getDriverById(revieweeId); }
        ratingService.submitRating(reviewer, reviewee, ride, score, comments);
    }

    public RideResponseDTO trackLocation(String rideId) {
        Ride ride = rideService.getRideById(rideId);
        return rideService.toResponseDTO(ride);
    }

    public List<RideResponseDTO> getUserRideHistory(String userId) {
        return rideService.getRidesByUser(userId).stream()
                .map(rideService::toResponseDTO).collect(Collectors.toList());
    }

    public List<RideResponseDTO> getDriverRideHistory(String driverId) {
        return rideService.getRidesByDriver(driverId).stream()
                .map(rideService::toResponseDTO).collect(Collectors.toList());
    }

    public List<RideResponseDTO> getAllRides() {
        return rideService.getAllRides().stream()
                .map(rideService::toResponseDTO).collect(Collectors.toList());
    }
}

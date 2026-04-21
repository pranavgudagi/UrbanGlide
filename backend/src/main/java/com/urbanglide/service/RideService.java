package com.urbanglide.service;

import com.urbanglide.adapter.PaymentAdapter;
import com.urbanglide.dto.RideRequestDTO;
import com.urbanglide.dto.RideResponseDTO;
import com.urbanglide.factory.RideFactory;
import com.urbanglide.model.*;
import com.urbanglide.model.enums.RideStatus;
import com.urbanglide.repository.RideRepository;
import com.urbanglide.service.interfaces.IFareCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.logging.Logger;

/**
 * RideService - Core ride management service
 * 
 * SOLID: Single Responsibility - Only handles ride operations
 * SOLID: Dependency Inversion - Depends on IFareCalculator abstraction
 * GRASP: Controller - Coordinates ride workflow
 */
@Service
public class RideService {

    private static final Logger log = Logger.getLogger(RideService.class.getName());
    private final RideRepository rideRepository;
    private final RideFactory rideFactory;
    private final IFareCalculator fareCalculator;
    private final PaymentAdapter paymentAdapter;

    @Autowired
    public RideService(RideRepository rideRepository,
                       RideFactory rideFactory,
                       @Qualifier("standardFareCalculator") IFareCalculator fareCalculator,
                       PaymentAdapter paymentAdapter) {
        this.rideRepository = rideRepository;
        this.rideFactory = rideFactory;
        this.fareCalculator = fareCalculator;
        this.paymentAdapter = paymentAdapter;
    }

    public Ride createRide(User user, RideRequestDTO dto) {
        Ride ride;
        if (dto.getEstimatedDistance() != null) {
            ride = rideFactory.createRideWithDistance(user, dto.getPickupLocation(),
                    dto.getDestination(), dto.getEstimatedDistance());
        } else {
            ride = rideFactory.createRide(user, dto.getPickupLocation(), dto.getDestination());
        }
        Ride saved = rideRepository.save(ride);
        log.info("Ride created: " + saved.getRideId() + " for user: " + user.getName());
        return saved;
    }

    public Ride assignDriver(String rideId, Driver driver) {
        Ride ride = getRideById(rideId);
        if (driver.acceptRide(ride)) {
            ride = rideRepository.save(ride);
            log.info("Driver " + driver.getName() + " assigned to ride " + rideId);
        }
        return ride;
    }

    public Ride startRide(String rideId, Driver driver) {
        Ride ride = getRideById(rideId);
        ride.setStatus(RideStatus.DRIVER_EN_ROUTE);
        ride = rideRepository.save(ride);
        driver.startRide(ride);
        ride.setStatus(RideStatus.RIDE_IN_PROGRESS);
        ride = rideRepository.save(ride);
        log.info("Ride " + rideId + " started");
        return ride;
    }

    public Ride endRide(String rideId, Driver driver, double distance) {
        Ride ride = getRideById(rideId);
        driver.endRide(ride);
        ride.setDistance(distance);
        double duration = ride.getDurationMinutes();
        if (duration <= 0) duration = distance * 3;
        double fare = fareCalculator.calculateFare(distance, duration, false);
        ride.setTotalFare(fare);
        ride.setStatus(RideStatus.FARE_CALCULATED);
        ride = rideRepository.save(ride);
        log.info("Ride " + rideId + " ended. Fare: ₹" + fare);
        return ride;
    }

    public Ride processPayment(String rideId) {
        Ride ride = getRideById(rideId);
        ride.setStatus(RideStatus.PAYMENT_PROCESSING);
        ride = rideRepository.save(ride);
        boolean paymentSuccess = paymentAdapter.processRidePayment(rideId, ride.getTotalFare());
        if (paymentSuccess) {
            ride.setStatus(RideStatus.PAYMENT_SUCCESSFUL);
            log.info("Payment successful for ride " + rideId);
        } else {
            ride.setStatus(RideStatus.PAYMENT_FAILED);
            log.warning("Payment failed for ride " + rideId);
        }
        ride = rideRepository.save(ride);
        return ride;
    }

    public Ride closeRide(String rideId) {
        Ride ride = getRideById(rideId);
        ride.setStatus(RideStatus.RIDE_CLOSED);
        return rideRepository.save(ride);
    }

    public Ride cancelRide(String rideId) {
        Ride ride = getRideById(rideId);
        ride.setStatus(RideStatus.CANCELLED);
        if (ride.getDriver() != null) {
            ride.getDriver().setIsAvailable(true);
        }
        return rideRepository.save(ride);
    }

    public Ride getRideById(String rideId) {
        return rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found: " + rideId));
    }

    public List<Ride> getRidesByUser(String userId) {
        return rideRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public List<Ride> getRidesByDriver(String driverId) {
        return rideRepository.findByDriverIdOrderByCreatedAtDesc(driverId);
    }

    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }

    public RideResponseDTO toResponseDTO(Ride ride) {
        return RideResponseDTO.builder()
                .rideId(ride.getRideId())
                .pickupLocation(ride.getPickupLocation())
                .destination(ride.getDestination())
                .distance(ride.getDistance())
                .startTime(ride.getStartTime())
                .endTime(ride.getEndTime())
                .totalFare(ride.getTotalFare())
                .status(ride.getStatus())
                .createdAt(ride.getCreatedAt())
                .userName(ride.getUser() != null ? ride.getUser().getName() : null)
                .userId(ride.getUser() != null ? ride.getUser().getId() : null)
                .driverName(ride.getDriver() != null ? ride.getDriver().getName() : null)
                .driverId(ride.getDriver() != null ? ride.getDriver().getId() : null)
                .vehicleDetails(ride.getDriver() != null && ride.getDriver().getVehicle() != null
                    ? ride.getDriver().getVehicle().getDetails() : null)
                .build();
    }
}

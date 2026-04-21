package com.urbanglide.controller;

import com.urbanglide.dto.RatingDTO;
import com.urbanglide.dto.RideRequestDTO;
import com.urbanglide.dto.RideResponseDTO;
import com.urbanglide.facade.RideManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * RideController - REST Controller for Ride operations
 * 
 * GRASP: Controller - Delegates to RideManager (Facade)
 * SOLID: Single Responsibility - Only handles HTTP request/response
 * 
 * Follows the Activity Diagram workflow:
 * Request Ride → Assign Driver → Start Ride → End Ride → 
 * Calculate Fare → Process Payment → Close Ride
 */
@RestController
@RequestMapping("/api/rides")
public class RideController {

    private final RideManager rideManager;

    @Autowired
    public RideController(RideManager rideManager) {
        this.rideManager = rideManager;
    }

    /**
     * Request a new ride (User action from Activity Diagram)
     */
    @PostMapping("/request")
    public ResponseEntity<?> requestRide(@RequestBody RideRequestDTO dto) {
        try {
            RideResponseDTO response = rideManager.requestRide(dto);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Accept a ride (Driver action)
     */
    @PostMapping("/{rideId}/accept")
    public ResponseEntity<?> acceptRide(@PathVariable String rideId, @RequestBody Map<String, String> body) {
        try {
            RideResponseDTO response = rideManager.acceptRide(rideId, body.get("driverId"));
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Start a ride (Driver navigated to pickup, starts trip)
     */
    @PostMapping("/{rideId}/start")
    public ResponseEntity<?> startRide(@PathVariable String rideId, @RequestBody Map<String, String> body) {
        try {
            RideResponseDTO response = rideManager.startRide(rideId, body.get("driverId"));
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * End a ride (Driver ends trip, fare calculated)
     */
    @PostMapping("/{rideId}/end")
    public ResponseEntity<?> endRide(@PathVariable String rideId, @RequestBody Map<String, Object> body) {
        try {
            String driverId = (String) body.get("driverId");
            Double distance = Double.parseDouble(body.get("distance").toString());
            RideResponseDTO response = rideManager.endRide(rideId, driverId, distance);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Process payment for a ride
     */
    @PostMapping("/{rideId}/pay")
    public ResponseEntity<?> processPayment(@PathVariable String rideId) {
        try {
            RideResponseDTO response = rideManager.processPayment(rideId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Cancel a ride
     */
    @PostMapping("/{rideId}/cancel")
    public ResponseEntity<?> cancelRide(@PathVariable String rideId) {
        try {
            RideResponseDTO response = rideManager.cancelRide(rideId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Track ride status
     */
    @GetMapping("/{rideId}")
    public ResponseEntity<?> trackRide(@PathVariable String rideId) {
        try {
            RideResponseDTO response = rideManager.trackLocation(rideId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get user's ride history
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RideResponseDTO>> getUserRides(@PathVariable String userId) {
        return ResponseEntity.ok(rideManager.getUserRideHistory(userId));
    }

    /**
     * Get driver's ride history
     */
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<RideResponseDTO>> getDriverRides(@PathVariable String driverId) {
        return ResponseEntity.ok(rideManager.getDriverRideHistory(driverId));
    }

    /**
     * Get all rides
     */
    @GetMapping
    public ResponseEntity<List<RideResponseDTO>> getAllRides() {
        return ResponseEntity.ok(rideManager.getAllRides());
    }

    /**
     * Submit a rating
     */
    @PostMapping("/{rideId}/rate")
    public ResponseEntity<?> rateRide(@PathVariable String rideId, @RequestBody RatingDTO dto) {
        try {
            dto.setRideId(rideId);
            rideManager.submitRating(rideId, dto.getReviewerId(), dto.getRevieweeId(),
                    dto.getScore(), dto.getComments());
            return ResponseEntity.ok(Map.of("message", "Rating submitted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}

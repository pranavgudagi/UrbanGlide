package com.urbanglide.dto;

import com.urbanglide.model.enums.RideStatus;
import java.time.LocalDateTime;

/**
 * DTO for ride response
 */
public class RideResponseDTO {
    private String rideId;
    private String pickupLocation;
    private String destination;
    private Double distance;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Double totalFare;
    private RideStatus status;
    private LocalDateTime createdAt;
    private String userName;
    private String userId;
    private String driverName;
    private String driverId;
    private String vehicleDetails;

    public RideResponseDTO() {}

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
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getDriverName() { return driverName; }
    public void setDriverName(String driverName) { this.driverName = driverName; }
    public String getDriverId() { return driverId; }
    public void setDriverId(String driverId) { this.driverId = driverId; }
    public String getVehicleDetails() { return vehicleDetails; }
    public void setVehicleDetails(String vehicleDetails) { this.vehicleDetails = vehicleDetails; }

    // Static builder helper
    public static RideResponseDTOBuilder builder() { return new RideResponseDTOBuilder(); }

    public static class RideResponseDTOBuilder {
        private final RideResponseDTO dto = new RideResponseDTO();

        public RideResponseDTOBuilder rideId(String v) { dto.rideId = v; return this; }
        public RideResponseDTOBuilder pickupLocation(String v) { dto.pickupLocation = v; return this; }
        public RideResponseDTOBuilder destination(String v) { dto.destination = v; return this; }
        public RideResponseDTOBuilder distance(Double v) { dto.distance = v; return this; }
        public RideResponseDTOBuilder startTime(LocalDateTime v) { dto.startTime = v; return this; }
        public RideResponseDTOBuilder endTime(LocalDateTime v) { dto.endTime = v; return this; }
        public RideResponseDTOBuilder totalFare(Double v) { dto.totalFare = v; return this; }
        public RideResponseDTOBuilder status(RideStatus v) { dto.status = v; return this; }
        public RideResponseDTOBuilder createdAt(LocalDateTime v) { dto.createdAt = v; return this; }
        public RideResponseDTOBuilder userName(String v) { dto.userName = v; return this; }
        public RideResponseDTOBuilder userId(String v) { dto.userId = v; return this; }
        public RideResponseDTOBuilder driverName(String v) { dto.driverName = v; return this; }
        public RideResponseDTOBuilder driverId(String v) { dto.driverId = v; return this; }
        public RideResponseDTOBuilder vehicleDetails(String v) { dto.vehicleDetails = v; return this; }
        public RideResponseDTO build() { return dto; }
    }
}

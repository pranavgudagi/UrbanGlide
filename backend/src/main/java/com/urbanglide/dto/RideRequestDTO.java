package com.urbanglide.dto;

/**
 * DTO for ride request from user
 */
public class RideRequestDTO {
    private String userId;
    private String pickupLocation;
    private String destination;
    private Double pickupLatitude;
    private Double pickupLongitude;
    private Double destLatitude;
    private Double destLongitude;
    private Double estimatedDistance;

    public RideRequestDTO() {}

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public Double getPickupLatitude() { return pickupLatitude; }
    public void setPickupLatitude(Double pickupLatitude) { this.pickupLatitude = pickupLatitude; }
    public Double getPickupLongitude() { return pickupLongitude; }
    public void setPickupLongitude(Double pickupLongitude) { this.pickupLongitude = pickupLongitude; }
    public Double getDestLatitude() { return destLatitude; }
    public void setDestLatitude(Double destLatitude) { this.destLatitude = destLatitude; }
    public Double getDestLongitude() { return destLongitude; }
    public void setDestLongitude(Double destLongitude) { this.destLongitude = destLongitude; }
    public Double getEstimatedDistance() { return estimatedDistance; }
    public void setEstimatedDistance(Double estimatedDistance) { this.estimatedDistance = estimatedDistance; }
}

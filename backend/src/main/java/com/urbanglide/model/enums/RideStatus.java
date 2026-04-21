package com.urbanglide.model.enums;

/**
 * Ride Status Enum - Maps to the State Diagram
 * 
 * States: RideRequested → DriverAssigned → DriverEnRoute → RideStarted →
 *         RideInProgress → RideCompleted → FareCalculated → PaymentProcessing →
 *         PaymentSuccessful / PaymentFailed → RideClosed / Cancelled
 */
public enum RideStatus {
    RIDE_REQUESTED,
    DRIVER_ASSIGNED,
    DRIVER_EN_ROUTE,
    RIDE_STARTED,
    RIDE_IN_PROGRESS,
    RIDE_COMPLETED,
    FARE_CALCULATED,
    PAYMENT_PROCESSING,
    PAYMENT_SUCCESSFUL,
    PAYMENT_FAILED,
    RIDE_CLOSED,
    CANCELLED
}

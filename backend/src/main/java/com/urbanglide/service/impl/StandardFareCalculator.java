package com.urbanglide.service.impl;

import com.urbanglide.service.interfaces.IFareCalculator;
import org.springframework.stereotype.Component;

/**
 * Standard Fare Calculator Implementation
 * 
 * SOLID: Open/Closed Principle - One of many possible fare strategies
 * GRASP: Polymorphism - Implements IFareCalculator interface
 * GRASP: Pure Fabrication - Service class to handle fare calculation logic
 * 
 * Fare Formula: baseFare + (distance * ratePerKm) + (time * ratePerMin)
 *              If surge: multiply by surgeMultiplier
 */
@Component("standardFareCalculator")
public class StandardFareCalculator implements IFareCalculator {

    private static final double BASE_FARE = 30.0;       // Base fare in rupees
    private static final double RATE_PER_KM = 12.0;     // Rate per kilometer
    private static final double RATE_PER_MIN = 2.0;     // Rate per minute
    private static final double SURGE_MULTIPLIER = 1.5;  // Surge pricing multiplier

    @Override
    public double calculateFare(double distance, double time, boolean isSurge) {
        double fare = BASE_FARE + (distance * RATE_PER_KM) + (time * RATE_PER_MIN);
        
        if (isSurge) {
            fare *= SURGE_MULTIPLIER;
        }

        // Round to 2 decimal places
        return Math.round(fare * 100.0) / 100.0;
    }

    @Override
    public String getStrategyName() {
        return "Standard Fare Calculator";
    }
}

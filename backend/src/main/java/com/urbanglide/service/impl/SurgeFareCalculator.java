package com.urbanglide.service.impl;

import com.urbanglide.service.interfaces.IFareCalculator;
import org.springframework.stereotype.Component;

/**
 * Surge/Premium Fare Calculator Implementation
 * 
 * SOLID: Open/Closed Principle - New pricing strategy without modifying existing
 * GRASP: Polymorphism - Alternative IFareCalculator implementation
 * 
 * Premium pricing with higher base fare and dynamic surge multiplier
 */
@Component("surgeFareCalculator")
public class SurgeFareCalculator implements IFareCalculator {

    private static final double BASE_FARE = 50.0;
    private static final double RATE_PER_KM = 18.0;
    private static final double RATE_PER_MIN = 3.0;
    private static final double SURGE_MULTIPLIER = 2.0;

    @Override
    public double calculateFare(double distance, double time, boolean isSurge) {
        double fare = BASE_FARE + (distance * RATE_PER_KM) + (time * RATE_PER_MIN);
        
        if (isSurge) {
            fare *= SURGE_MULTIPLIER;
        }

        return Math.round(fare * 100.0) / 100.0;
    }

    @Override
    public String getStrategyName() {
        return "Surge/Premium Fare Calculator";
    }
}

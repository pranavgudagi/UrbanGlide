package com.urbanglide.service.interfaces;

/**
 * IFareCalculator Interface (from Class Diagram)
 * 
 * SOLID: Interface Segregation Principle - Focused interface for fare calculation
 * SOLID: Open/Closed Principle - New fare strategies can be added without modifying existing code
 * SOLID: Dependency Inversion Principle - High-level modules depend on this abstraction
 * GRASP: Polymorphism - Different implementations for different fare strategies
 */
public interface IFareCalculator {

    /**
     * Calculate fare based on distance, time, and surge pricing
     * 
     * @param distance Distance in kilometers
     * @param time     Duration in minutes
     * @param isSurge  Whether surge pricing is active
     * @return Calculated fare amount
     */
    double calculateFare(double distance, double time, boolean isSurge);

    /**
     * Get the name of this fare calculator strategy
     */
    String getStrategyName();
}

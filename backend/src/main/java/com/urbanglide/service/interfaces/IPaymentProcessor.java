package com.urbanglide.service.interfaces;

/**
 * IPaymentProcessor Interface (from Class Diagram)
 * 
 * SOLID: Interface Segregation Principle - Focused interface for payment processing
 * SOLID: Dependency Inversion Principle - Services depend on abstraction, not concrete payment gateways
 * Structural: Adapter Pattern - Concrete implementations adapt external payment APIs
 */
public interface IPaymentProcessor {

    /**
     * Process a payment transaction
     * 
     * @param amount The amount to process
     * @return true if transaction was successful, false otherwise
     */
    boolean processTransaction(double amount);

    /**
     * Refund a payment
     * 
     * @param transactionId The transaction to refund
     * @param amount        The amount to refund
     * @return true if refund was successful
     */
    boolean refundTransaction(String transactionId, double amount);

    /**
     * Get payment processor name
     */
    String getProcessorName();
}

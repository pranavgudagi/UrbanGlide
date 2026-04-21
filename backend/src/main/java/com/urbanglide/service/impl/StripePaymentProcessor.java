package com.urbanglide.service.impl;

import com.urbanglide.service.interfaces.IPaymentProcessor;
import org.springframework.stereotype.Component;
import java.util.logging.Logger;

/**
 * Stripe Payment Processor Implementation
 * 
 * SOLID: Dependency Inversion - Implements IPaymentProcessor abstraction
 * Structural: Adapter Pattern - Adapts external Stripe API to our interface
 * GRASP: Low Coupling - Other services depend on IPaymentProcessor, not this class
 */
@Component
public class StripePaymentProcessor implements IPaymentProcessor {

    private static final Logger log = Logger.getLogger(StripePaymentProcessor.class.getName());

    @Override
    public boolean processTransaction(double amount) {
        log.info("Processing payment of ₹" + amount + " via Stripe");

        if (amount <= 0) {
            log.severe("Invalid payment amount: " + amount);
            return false;
        }

        // Simulate payment success (always succeeds for demo)
        log.info("Payment of ₹" + amount + " processed successfully");
        return true;
    }

    @Override
    public boolean refundTransaction(String transactionId, double amount) {
        log.info("Refunding ₹" + amount + " for transaction " + transactionId);
        return true;
    }

    @Override
    public String getProcessorName() {
        return "Stripe Payment Processor";
    }
}

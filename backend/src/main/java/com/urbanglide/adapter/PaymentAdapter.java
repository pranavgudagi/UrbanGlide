package com.urbanglide.adapter;

import com.urbanglide.service.interfaces.IPaymentProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.logging.Logger;

/**
 * PaymentAdapter - Adapter Pattern (Structural Design Pattern)
 * 
 * Structural: Adapter Pattern - Adapts the IPaymentProcessor interface
 * SOLID: Dependency Inversion - Depends on IPaymentProcessor abstraction
 * GRASP: Indirection - Intermediate layer between services and payment gateway
 */
@Component
public class PaymentAdapter {

    private static final Logger log = Logger.getLogger(PaymentAdapter.class.getName());
    private final IPaymentProcessor paymentProcessor;

    @Autowired
    public PaymentAdapter(IPaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public boolean processRidePayment(String rideId, double amount) {
        log.info("PaymentAdapter: Processing payment for ride " + rideId + " - Amount: ₹" + amount);
        if (amount <= 0) {
            log.severe("Invalid payment amount for ride " + rideId);
            return false;
        }
        boolean result = paymentProcessor.processTransaction(amount);
        if (result) {
            log.info("Payment successful for ride " + rideId);
        } else {
            log.warning("Payment failed for ride " + rideId);
        }
        return result;
    }

    public boolean processRefund(String rideId, String transactionId, double amount) {
        log.info("PaymentAdapter: Processing refund for ride " + rideId);
        return paymentProcessor.refundTransaction(transactionId, amount);
    }

    public String getActiveProcessor() {
        return paymentProcessor.getProcessorName();
    }
}

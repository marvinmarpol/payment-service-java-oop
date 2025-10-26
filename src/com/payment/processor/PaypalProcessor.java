package com.payment.processor;

// ============================================================================
// STRATEGY PATTERN + DEPENDENCY INVERSION (SOLID)
// Different payment processing strategies
// ============================================================================

public class PaypalProcessor implements PaymentProcessor, RefundProcessor {

    @Override
    public boolean processPayment(long amount) {
        if (PaymentProcessor.isValidAmount(amount)) {
            logTransaction("Processing PayPal payment: $" + amount);
            return true;
        }

        return false;
    }

    @Override
    public boolean processRefund(long amount) {
        logTransaction("Processing PayPal refund: $" + amount);
        return true;
    }

}

package com.payment.processor;

// ============================================================================
// STRATEGY PATTERN + DEPENDENCY INVERSION (SOLID)
// Different payment processing strategies
// ============================================================================

public class CreditCardProcessor implements PaymentProcessor {


    @Override
    public boolean processPayment(long amount) {
        if (PaymentProcessor.isValidAmount(amount)) {
            logTransaction("Processing credit card payment: $" + amount);
            return true;
        }
        return false;
    }

}

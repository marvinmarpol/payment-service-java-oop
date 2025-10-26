package com.payment.processor;

public class CryptoPaymentProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(long amount) {
        if (PaymentProcessor.isValidAmount(amount)) {
            logTransaction("Processing crypto payment: $" + amount);
            return true;
        }
        return false;
    }

    @Override
    public void logTransaction(String message) {
        PaymentProcessor.super.logTransaction(message);
    }
}

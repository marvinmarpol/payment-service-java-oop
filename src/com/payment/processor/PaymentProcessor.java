package com.payment.processor;

import java.time.LocalDateTime;

// ============================================================================
// INTERFACE WITH DEFAULT METHODS (Java 8+)
// Shows: Interface Segregation Principle (SOLID)
// ============================================================================
public interface PaymentProcessor {
    public boolean processPayment(long amount);

    // Default method - Modern Java feature
    default void logTransaction(String message) {
        System.out.println(LocalDateTime.now() + " : " + message);
    }

    // Static method in interface - Java 8+
    public static boolean isValidAmount(long amount) {
        return amount > 0 && amount < 100_000_000;
    }

}

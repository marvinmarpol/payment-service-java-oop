package com.payment.transaction;

import com.payment.method.PaymentMethod;

import java.time.LocalDateTime;

// ============================================================================
// RECORD (Java 16+) - Immutable data carriers
// Traditional: Lots of boilerplate (constructor, getters, equals, hashCode, toString)
// Modern: One line!
// ============================================================================
public record Transaction(String id, long amount, PaymentMethod method, LocalDateTime timestamp) {

    public Transaction {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

}

package com.payment;

// ============================================================================
// MAIN SERVICE CLASS - Demonstrates:
// - Single Responsibility Principle
// - Open/Closed Principle
// - Dependency Inversion
// ============================================================================

import com.payment.method.PaymentMethod;
import com.payment.observer.PaymentObserver;
import com.payment.processor.PaymentProcessor;
import com.payment.processor.PaymentProcessorFactory;
import com.payment.request.PaymentRequest;
import com.payment.transaction.Transaction;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class PaymentService {
    private final List<PaymentObserver> observers = new ArrayList<>();
    private final List<Transaction> transactions = new ArrayList<>();

    public void addObserver(PaymentObserver observer) {
        observers.add(observer);
    }

    public void processPayment(PaymentRequest request) {
        PaymentProcessor processor = PaymentProcessorFactory.createPaymentProcessor(request.getMethod());

        try {
            processor.processPayment(request.getAmount());

            Transaction transaction = new Transaction(
                    UUID.randomUUID().toString(),
                    request.getAmount(),
                    request.getMethod(),
                    LocalDateTime.now()
            );

            transactions.add(transaction);
            notifyPaymentCompleted(transaction);


        } catch (Exception e) {
            notifyPaymentFailed(request.getMethod(), e.getLocalizedMessage());
        }

    }

    private void notifyPaymentCompleted(Transaction transaction) {
        observers.forEach(obs -> obs.onPaymentCompleted(transaction));
    }

    private void notifyPaymentFailed(PaymentMethod method, String reason) {
        observers.forEach(obs -> obs.onPaymentFailed(method, reason));
    }

    // Modern: Stream API with method references
    public long getTotalRevenue() {
        // can be this way with method reference
        // return transactions.stream().mapToLong(Transaction::amount).sum();

        return transactions.stream().mapToLong(t -> t.amount()).sum();
    }

    // Modern: Collectors and grouping
    public Map<String, Long> getTransactionsByPaymentType() {
        return transactions.stream().collect(
                Collectors.groupingBy(
                        t -> t.method().getType(),
                        Collectors.counting()
                )
        );
    }

    // Modern: Optional instead of null
    public Optional<Transaction> findTransactionById(String id) {
        return transactions.stream().filter(t -> t.id().equals(id)).findFirst();
    }

    // Modern: Text blocks (Java 15+) for multi-line strings
    public String generateReport() {
        return """
                ========== PAYMENT REPORT ==========
                Total Transactions: %d
                Total Revenue: $%d
                Payment Methods Used: %s
                ====================================
                """.formatted(
                transactions.size(),
                getTotalRevenue(),
                getTransactionsByPaymentType()
        );
    }

}

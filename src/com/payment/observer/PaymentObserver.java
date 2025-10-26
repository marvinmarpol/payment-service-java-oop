package com.payment.observer;

import com.payment.method.PaymentMethod;
import com.payment.transaction.Transaction;

public interface PaymentObserver {
    void onPaymentCompleted(Transaction transaction);

    void onPaymentFailed(PaymentMethod method, String reason);

    default void logNotification(String message) {
        System.out.println("Event received: " + message);
    }
}

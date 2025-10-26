package com.payment.observer;

import com.payment.method.PaymentMethod;
import com.payment.transaction.Transaction;

public class EmailNotificationObserver implements PaymentObserver {
    @Override
    public void onPaymentCompleted(Transaction transaction) {
        logNotification("Email Payment completed - " + transaction.id());
    }

    @Override
    public void onPaymentFailed(PaymentMethod method, String reason) {
        logNotification("Email Payment completed - " + method.getType() + " - " + reason);
    }
}

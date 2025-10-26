package com.payment.observer;

import com.payment.method.PaymentMethod;
import com.payment.transaction.Transaction;


// ============================================================================
// OBSERVER PATTERN - For event notifications
// ============================================================================

public class SMSNotificationObserver implements PaymentObserver {

    @Override
    public void onPaymentCompleted(Transaction transaction) {
        System.out.println("SMS: Payment of $" + transaction.amount() + " completed");
    }

    @Override
    public void onPaymentFailed(PaymentMethod method, String reason) {
        System.out.println("SMS: Payment failed -" + method.getType() + " - " + reason);
    }

}

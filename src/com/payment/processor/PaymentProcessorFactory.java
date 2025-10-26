package com.payment.processor;

// ============================================================================
// FACTORY PATTERN + PATTERN MATCHING (Java 21+)
// ============================================================================

import com.payment.method.CreditCard;
import com.payment.method.CryptoPayment;
import com.payment.method.PaymentMethod;
import com.payment.method.Paypal;

public class PaymentProcessorFactory {

    public static PaymentProcessor createPaymentProcessor(PaymentMethod method) {
        return switch (method) {
            case CreditCard cc -> new CreditCardProcessor();
            case Paypal pp -> new PaypalProcessor();
            case CryptoPayment cp -> new CryptoPaymentProcessor();
            default -> throw new IllegalArgumentException("Unknown payment method");
        };
    }

    // Traditional approach (still works)
    public static PaymentProcessor createTraditionalPaymentProcessor(PaymentMethod method) {
        if (method instanceof CreditCard) {
            return new CreditCardProcessor();
        } else if (method instanceof Paypal) {
            return new PaypalProcessor();
        } else if (method instanceof CryptoPayment) {
            return new CryptoPaymentProcessor();
        }

        throw new IllegalArgumentException("Unknown payment method");
    }

}

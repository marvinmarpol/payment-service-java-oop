package com.payment.method;

// ============================================================================
// SEALED CLASSES (Java 17+) - Controls inheritance hierarchy
// Traditional Java: Any class could extend PaymentMethod
// Modern Java: Only specified classes can extend it
// ============================================================================

sealed public abstract class PaymentMethod permits CreditCard, Paypal, CryptoPayment {
    protected final String id;
    protected final String owner;

    protected PaymentMethod(String id, String owner) {
        this.id = id;
        this.owner = owner;
    }

    public abstract String getType();

}

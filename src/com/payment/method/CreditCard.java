package com.payment.method;

// ============================================================================
// FINAL CLASSES - Demonstrating OOP encapsulation
// ============================================================================
final public class CreditCard extends PaymentMethod {
    private final String cardNumber;
    private final String cvv;

    public CreditCard(String id, String owner, String cardNumber, String cvv) {
        super(id, owner);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public String getType() {
        return "Credit Card";
    }

    public String getMaskedNumber() {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }

}

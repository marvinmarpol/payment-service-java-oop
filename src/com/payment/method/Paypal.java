package com.payment.method;

final public class Paypal extends PaymentMethod {
    private final String email;

    public Paypal(String id, String owner, String email) {
        super(id, email);
        this.email = email;
    }

    @Override
    public String getType() {
        return "Paypal";
    }
}

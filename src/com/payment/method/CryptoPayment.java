package com.payment.method;

public final class CryptoPayment extends PaymentMethod {
    private final String walletAddress;

    public CryptoPayment(String id, String owner, String walletAddress) {
        super(id, owner);
        this.walletAddress = walletAddress;
    }

    @Override
    public String getType() {
        return "Cryptocurrency";
    }

}

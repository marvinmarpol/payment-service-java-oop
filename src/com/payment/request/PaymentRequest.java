package com.payment.request;

// ============================================================================
// BUILDER PATTERN - For complex object creation
// ============================================================================

import com.payment.method.PaymentMethod;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentRequest {
    private final long amount;
    private final PaymentMethod method;
    private final String description;
    private final Optional<String> invoiceId;
    private final List<String> metadata;

    public static class Builder {
        private long amount;
        private PaymentMethod method;
        private String description = "";
        private String invoiceId;
        private List<String> metadata = new ArrayList<>();

        public Builder amount(long amount) {
            this.amount = amount;
            return this;
        }

        public Builder method(PaymentMethod method) {
            this.method = method;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder invoiceId(String invoiceId) {
            this.invoiceId = invoiceId;
            return this;
        }

        public Builder addMetadata(String data) {
            this.metadata.add(data);
            return this;
        }

        public PaymentRequest build() {
            return new PaymentRequest(this);
        }
    }

    private PaymentRequest(Builder builder) {
        this.amount = builder.amount;
        this.method = builder.method;
        this.description = builder.description;
        this.invoiceId = Optional.ofNullable(builder.invoiceId);
        this.metadata = List.copyOf(builder.metadata);
    }

    public long getAmount() {
        return amount;
    }

    public PaymentMethod getMethod() {
        return method;
    }

    public String getDescription() {
        return description;
    }

    public Optional<String> getInvoiceId() {
        return invoiceId;
    }

}

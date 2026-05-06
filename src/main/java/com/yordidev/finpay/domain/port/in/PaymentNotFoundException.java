package com.yordidev.finpay.domain.port.in;


public class PaymentNotFoundException extends RuntimeException {

    private final String referenceId;

    public PaymentNotFoundException(String referenceId) {
        super(String.format("Payment not found for referenceId: %s", referenceId));
        this.referenceId = referenceId;
    }

    public PaymentNotFoundException(Long id) {
        super(String.format("Payment not found for id: %d", id));
        this.referenceId = String.valueOf(id);
    }

    public String getReferenceId() {
        return referenceId;
    }
}

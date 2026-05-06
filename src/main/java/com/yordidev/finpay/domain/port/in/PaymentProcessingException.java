package com.yordidev.finpay.domain.port.in;


public class PaymentProcessingException extends RuntimeException {

    private final String referenceId;
    private final String errorCode;

    public PaymentProcessingException(String referenceId, String errorCode, String message) {
        super(message);
        this.referenceId = referenceId;
        this.errorCode = errorCode;
    }

    public PaymentProcessingException(String referenceId, String message, Throwable cause) {
        super(message, cause);
        this.referenceId = referenceId;
        this.errorCode = "GATEWAY_ERROR";
    }

    public String getReferenceId() { return referenceId; }
    public String getErrorCode()   { return errorCode; }
}
package com.yordidev.finpay.domain.model;

import lombok.Builder;
import lombok.Getter;
import lombok.With;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.yordidev.finpay.domain.model.enums.PaymentStatus;


@Getter
@Builder(toBuilder = true)
@With
public class Payment {

    private final Long id;
    private final String referenceId;   // External UUID for API exposure
    private final Long merchantId;
    private final BigDecimal amount;
    private final String currency;
    private final String description;
    private final String qrCode;        // Base64-encoded QR image or token
    private final PaymentStatus status;
    private final String createdBy;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final LocalDateTime expiresAt;

 
    public static Payment create(Long merchantId, BigDecimal amount, String currency,
                                 String description, String createdBy) {
        LocalDateTime now = LocalDateTime.now();
        return Payment.builder()
                .referenceId(UUID.randomUUID().toString())
                .merchantId(merchantId)
                .amount(amount)
                .currency(currency)
                .description(description)
                .qrCode(generateQrToken(merchantId, amount))
                .status(PaymentStatus.PENDING)
                .createdBy(createdBy)
                .createdAt(now)
                .updatedAt(now)
                .expiresAt(now.plusMinutes(15))  // QR expires in 15 minutes
                .build();
    }

    public boolean isProcessable() {
        return status == PaymentStatus.PENDING && LocalDateTime.now().isBefore(expiresAt);
    }

    public Payment transitionTo(PaymentStatus newStatus) {
        validateTransition(newStatus);
        return this.withStatus(newStatus).withUpdatedAt(LocalDateTime.now());
    }

    private void validateTransition(PaymentStatus newStatus) {
        boolean valid = switch (this.status) {
            case PENDING   -> newStatus == PaymentStatus.SUCCESS
                           || newStatus == PaymentStatus.FAILED
                           || newStatus == PaymentStatus.CANCELLED
                           || newStatus == PaymentStatus.EXPIRED;
            case FAILED    -> newStatus == PaymentStatus.PENDING; 
            default        -> false;
        };
        if (!valid) {
            throw new IllegalStateException(
                    String.format("Cannot transition payment from [%s] to [%s]", this.status, newStatus));
        }
    }

    private static String generateQrToken(Long merchantId, BigDecimal amount) {
        // In production: call a QR library (e.g., ZXing) to produce a real QR image/token
        return "QR-" + merchantId + "-" + amount.toPlainString() + "-" + UUID.randomUUID().toString().substring(0, 8);
    }
}

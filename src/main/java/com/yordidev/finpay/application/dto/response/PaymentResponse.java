package com.yordidev.finpay.application.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.yordidev.finpay.domain.model.enums.PaymentStatus;


@Data
@Builder
@Schema(description = "Payment resource representation")
public class PaymentResponse {

    @Schema(description = "Public payment identifier (UUID)", example = "a1b2c3d4-e5f6-7890-abcd-ef1234567890")
    private String referenceId;

    @Schema(description = "Merchant identifier", example = "1001")
    private Long merchantId;

    @Schema(description = "Payment amount", example = "150.00")
    private BigDecimal amount;

    @Schema(description = "ISO 4217 currency code", example = "PEN")
    private String currency;

    @Schema(description = "Payment description", example = "Purchase at FinStore #4821")
    private String description;

    @Schema(description = "QR code token or Base64 image data")
    private String qrCode;

    @Schema(description = "Current payment status", example = "PENDING")
    private PaymentStatus status;

    @Schema(description = "Username that created this payment", example = "merchant_user")
    private String createdBy;

    @Schema(description = "Creation timestamp")
    private LocalDateTime createdAt;

    @Schema(description = "Last update timestamp")
    private LocalDateTime updatedAt;

    @Schema(description = "QR code expiry timestamp")
    private LocalDateTime expiresAt;
}
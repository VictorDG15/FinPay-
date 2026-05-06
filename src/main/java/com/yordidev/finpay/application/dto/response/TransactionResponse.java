package com.yordidev.finpay.application.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.yordidev.finpay.domain.model.enums.TransactionStatus;

@Data
@Builder
@Schema(description = "Gateway transaction record")
public class TransactionResponse {

    @Schema(description = "Transaction internal ID", example = "42")
    private Long id;

    @Schema(description = "Associated payment reference ID")
    private String paymentReferenceId;

    @Schema(description = "Gateway-assigned transaction ID", example = "NB-20240115-XYZ789")
    private String gatewayTransactionId;

    @Schema(description = "Charged amount", example = "150.00")
    private BigDecimal amount;

    @Schema(description = "Transaction processing status", example = "APPROVED")
    private TransactionStatus status;

    @Schema(description = "Gateway response code", example = "00")
    private String gatewayResponseCode;

    @Schema(description = "Gateway response message", example = "Transaction approved")
    private String gatewayResponseMessage;

    @Schema(description = "Timestamp when the gateway responded")
    private LocalDateTime processedAt;

    @Schema(description = "Transaction creation timestamp")
    private LocalDateTime createdAt;
}

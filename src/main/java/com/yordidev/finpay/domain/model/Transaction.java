package com.yordidev.finpay.domain.model;


import lombok.Builder;
import lombok.Getter;
import lombok.With;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.yordidev.finpay.domain.model.enums.TransactionStatus;


@Getter
@Builder(toBuilder = true)
@With
public class Transaction {

    private final Long id;
    private final Long paymentId;
    private final String gatewayTransactionId;  // ID returned by Niubiz 
    private final BigDecimal amount;
    private final TransactionStatus status;
    private final String gatewayResponseCode;
    private final String gatewayResponseMessage;
    private final LocalDateTime processedAt;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public static Transaction initiate(Long paymentId, BigDecimal amount) {
        LocalDateTime now = LocalDateTime.now();
        return Transaction.builder()
                .paymentId(paymentId)
                .amount(amount)
                .status(TransactionStatus.INITIATED)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    public Transaction approve(String gatewayTxId, String responseCode) {
        return this.toBuilder()
                .gatewayTransactionId(gatewayTxId)
                .gatewayResponseCode(responseCode)
                .gatewayResponseMessage("Transaction approved")
                .status(TransactionStatus.APPROVED)
                .processedAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    public Transaction reject(String gatewayTxId, String responseCode, String message) {
        return this.toBuilder()
                .gatewayTransactionId(gatewayTxId)
                .gatewayResponseCode(responseCode)
                .gatewayResponseMessage(message)
                .status(TransactionStatus.REJECTED)
                .processedAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }
}

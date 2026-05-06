package com.yordidev.finpay.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.yordidev.finpay.domain.model.enums.TransactionStatus;


@Entity
@Table(name = "transactions", indexes = {
        @Index(name = "idx_transactions_payment_id",         columnList = "payment_id"),
        @Index(name = "idx_transactions_status",             columnList = "status"),
        @Index(name = "idx_transactions_gateway_tx_id",      columnList = "gateway_transaction_id")
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity extends BaseAuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_id", nullable = false)
    private PaymentEntity payment;

    @Column(name = "gateway_transaction_id", length = 100)
    private String gatewayTransactionId;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TransactionStatus status;

    @Column(name = "gateway_response_code", length = 10)
    private String gatewayResponseCode;

    @Column(name = "gateway_response_message", length = 255)
    private String gatewayResponseMessage;

    @Column(name = "processed_at")
    private LocalDateTime processedAt;
}
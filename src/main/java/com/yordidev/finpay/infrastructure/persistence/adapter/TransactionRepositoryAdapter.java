package com.yordidev.finpay.infrastructure.persistence.adapter;

import com.yordidev.finpay.domain.model.Transaction;
import com.yordidev.finpay.domain.port.in.TransactionRepositoryPort;
import com.yordidev.finpay.infrastructure.persistence.entity.PaymentEntity;
import com.yordidev.finpay.infrastructure.persistence.entity.TransactionEntity;
import com.yordidev.finpay.infrastructure.persistence.repository.TransactionJpaRepository;
import com.yordidev.finpay.infrastructure.persistence.repository.PaymentJpaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Driven adapter: implements the {@link TransactionRepositoryPort} output port.
 */
@Component
@RequiredArgsConstructor
public class TransactionRepositoryAdapter implements TransactionRepositoryPort {

    private final TransactionJpaRepository transactionJpaRepository;
    private final PaymentJpaRepository     paymentJpaRepository;

    @Override
    public Transaction save(Transaction transaction) {
        TransactionEntity entity = toEntity(transaction);
        TransactionEntity saved = transactionJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        return transactionJpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Transaction> findByPaymentId(Long paymentId) {
        return transactionJpaRepository.findByPaymentId(paymentId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    // ── Private mapping helpers ───────────────────────────────────────────────

    private TransactionEntity toEntity(Transaction tx) {
        PaymentEntity paymentRef = paymentJpaRepository.getReferenceById(tx.getPaymentId());
        TransactionEntity entity = TransactionEntity.builder()
                .payment(paymentRef)
                .gatewayTransactionId(tx.getGatewayTransactionId())
                .amount(tx.getAmount())
                .status(tx.getStatus())
                .gatewayResponseCode(tx.getGatewayResponseCode())
                .gatewayResponseMessage(tx.getGatewayResponseMessage())
                .processedAt(tx.getProcessedAt())
                .build();
        if (tx.getId() != null) entity.setId(tx.getId());
        if (tx.getCreatedAt() != null) entity.setCreatedAt(tx.getCreatedAt());
        if (tx.getUpdatedAt() != null) entity.setUpdatedAt(tx.getUpdatedAt());
        return entity;
    }

    private Transaction toDomain(TransactionEntity entity) {
        return Transaction.builder()
                .id(entity.getId())
                .paymentId(entity.getPayment().getId())
                .gatewayTransactionId(entity.getGatewayTransactionId())
                .amount(entity.getAmount())
                .status(entity.getStatus())
                .gatewayResponseCode(entity.getGatewayResponseCode())
                .gatewayResponseMessage(entity.getGatewayResponseMessage())
                .processedAt(entity.getProcessedAt())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }
}

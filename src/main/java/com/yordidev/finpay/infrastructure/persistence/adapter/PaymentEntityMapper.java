package com.yordidev.finpay.infrastructure.persistence.adapter;

import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.infrastructure.persistence.entity.PaymentEntity;
import org.springframework.stereotype.Component;

@Component
public class PaymentEntityMapper {

    public Payment toDomain(PaymentEntity entity) {
        return Payment.builder()
                .id(entity.getId())
                .referenceId(entity.getReferenceId())
                .merchantId(entity.getMerchantId())
                .amount(entity.getAmount())
                .currency(entity.getCurrency())
                .description(entity.getDescription())
                .qrCode(entity.getQrCode())
                .status(entity.getStatus())
                .createdBy(entity.getCreatedBy())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .expiresAt(entity.getExpiresAt())
                .build();
    }

    public PaymentEntity toEntity(Payment domain) {
        PaymentEntity entity = PaymentEntity.builder()
                .id(domain.getId())
                .referenceId(domain.getReferenceId())
                .merchantId(domain.getMerchantId())
                .amount(domain.getAmount())
                .currency(domain.getCurrency())
                .description(domain.getDescription())
                .qrCode(domain.getQrCode())
                .status(domain.getStatus())
                .expiresAt(domain.getExpiresAt())
                .build();
        entity.setCreatedBy(domain.getCreatedBy());
        entity.setCreatedAt(domain.getCreatedAt());
        entity.setUpdatedAt(domain.getUpdatedAt());
        return entity;
    }
}

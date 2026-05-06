package com.yordidev.finpay.infrastructure.persistence.adapter;

import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.domain.model.enums.PaymentStatus;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.yordidev.finpay.domain.port.in.PaymentRepositoryPort;
import com.yordidev.finpay.infrastructure.persistence.entity.PaymentEntity;
import com.yordidev.finpay.infrastructure.persistence.repository.PaymentJpaRepository;


@Component
@RequiredArgsConstructor
public class PaymentRepositoryAdapter implements PaymentRepositoryPort {

    private final PaymentJpaRepository jpaRepository;
    private final PaymentEntityMapper  mapper;

    @Override
    public Payment save(Payment payment) {
        PaymentEntity entity = toEntity(payment);
        PaymentEntity saved = jpaRepository.save(entity);
        return mapper.toDomain(saved);
    }

    @Override
    public Optional<Payment> findByReferenceId(String referenceId) {
        return jpaRepository.findByReferenceId(referenceId).map(mapper::toDomain);
    }

    @Override
    public Optional<Payment> findById(Long id) {
        return jpaRepository.findById(id).map(mapper::toDomain);
    }

    @Override
    public Page<Payment> findAll(Pageable pageable) {
        return jpaRepository.findAll(pageable).map(mapper::toDomain);
    }

    @Override
    public Page<Payment> findAllByMerchantId(Long merchantId, Pageable pageable) {
        return jpaRepository.findAllByMerchantId(merchantId, pageable).map(mapper::toDomain);
    }

    @Override
    public List<Payment> findAllByStatus(PaymentStatus status) {
        return jpaRepository.findAllByStatus(status).stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    /**
     * Converts a domain Payment to a PaymentEntity, preserving the ID for updates.
     */
    private PaymentEntity toEntity(Payment payment) {
        PaymentEntity entity = mapper.toEntity(payment);
        // Restore the DB ID for updates (mapper ignores it to stay pure)
        if (payment.getId() != null) {
            entity.setId(payment.getId());
        }
        // Manually set auditing fields that come from the domain model
        entity.setCreatedAt(payment.getCreatedAt());
        entity.setUpdatedAt(payment.getUpdatedAt());
        entity.setCreatedBy(payment.getCreatedBy());
        return entity;
    }
}

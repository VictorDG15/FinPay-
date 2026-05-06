package com.yordidev.finpay.infrastructure.persistence.repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import com.yordidev.finpay.domain.model.enums.PaymentStatus;
import com.yordidev.finpay.infrastructure.persistence.entity.PaymentEntity;

@Repository
public interface PaymentJpaRepository extends JpaRepository<PaymentEntity, Long> {

    Optional<PaymentEntity> findByReferenceId(String referenceId);

    Page<PaymentEntity> findAllByMerchantId(Long merchantId, Pageable pageable);

    List<PaymentEntity> findAllByStatus(PaymentStatus status);

    @Query("SELECT p FROM PaymentEntity p WHERE p.status = 'PENDING' AND p.expiresAt < CURRENT_TIMESTAMP")
    List<PaymentEntity> findExpiredPendingPayments();
}

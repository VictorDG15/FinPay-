package com.yordidev.finpay.domain.port.in;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.domain.model.enums.PaymentStatus;


public interface PaymentRepositoryPort {

    Payment save(Payment payment);

    Optional<Payment> findByReferenceId(String referenceId);

    Optional<Payment> findById(Long id);

    Page<Payment> findAll(Pageable pageable);

    Page<Payment> findAllByMerchantId(Long merchantId, Pageable pageable);

    List<Payment> findAllByStatus(PaymentStatus status);
}
package com.yordidev.finpay.application.service;

import com.yordidev.finpay.application.dto.request.CreatePaymentRequest;
import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.domain.model.Transaction;
import com.yordidev.finpay.domain.model.enums.PaymentStatus;
import com.yordidev.finpay.domain.port.in.CreatePaymentUseCase;
import com.yordidev.finpay.domain.port.in.GetPaymentUseCase;
import com.yordidev.finpay.domain.port.in.PaymentGatewayPort;
import com.yordidev.finpay.domain.port.in.PaymentNotFoundException;
import com.yordidev.finpay.domain.port.in.PaymentProcessingException;
import com.yordidev.finpay.domain.port.in.PaymentRepositoryPort;
import com.yordidev.finpay.domain.port.in.ProcessTransactionUseCase;
import com.yordidev.finpay.domain.port.in.TransactionRepositoryPort;
import com.yordidev.finpay.infrastructure.gateway.dto.GatewayResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PaymentApplicationService implements CreatePaymentUseCase, GetPaymentUseCase, ProcessTransactionUseCase {

    private final PaymentRepositoryPort paymentRepository;
    private final TransactionRepositoryPort transactionRepository;
    private final PaymentGatewayPort paymentGateway;

    @Override
    @Transactional
    public Payment execute(CreatePaymentRequest request, String createdBy) {
        Payment payment = Payment.create(
                request.getMerchantId(),
                request.getAmount(),
                request.getCurrency().toUpperCase(),
                request.getDescription(),
                createdBy
        );
        return paymentRepository.save(payment);
    }

    @Override
    @Transactional(readOnly = true)
    public Payment getByReferenceId(String referenceId) {
        return paymentRepository.findByReferenceId(referenceId)
                .orElseThrow(() -> new PaymentNotFoundException(referenceId));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Payment> getAll(Pageable pageable) {
        return paymentRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Payment> getAllByMerchant(Long merchantId, Pageable pageable) {
        return paymentRepository.findAllByMerchantId(merchantId, pageable);
    }

    @Override
    @Transactional
    public Transaction process(String referenceId) {
        Payment payment = getByReferenceId(referenceId);
        if (!payment.isProcessable()) {
            throw new PaymentProcessingException(referenceId, "PAYMENT_NOT_PROCESSABLE",
                    "Payment is not pending or the QR code has expired");
        }

        Transaction transaction = transactionRepository.save(Transaction.initiate(payment.getId(), payment.getAmount()));
        GatewayResponse gatewayResponse = paymentGateway.charge(payment);

        Transaction processedTransaction = gatewayResponse.isApproved()
                ? transaction.approve(gatewayResponse.getGatewayTransactionId(), gatewayResponse.getResponseCode())
                : transaction.reject(gatewayResponse.getGatewayTransactionId(),
                        gatewayResponse.getResponseCode(),
                        gatewayResponse.getResponseMessage());

        PaymentStatus newStatus = gatewayResponse.isApproved() ? PaymentStatus.SUCCESS : PaymentStatus.FAILED;
        paymentRepository.save(payment.transitionTo(newStatus));
        return transactionRepository.save(processedTransaction);
    }
}

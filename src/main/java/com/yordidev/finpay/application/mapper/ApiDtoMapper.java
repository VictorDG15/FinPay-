package com.yordidev.finpay.application.mapper;

import com.yordidev.finpay.application.dto.response.PaymentResponse;
import com.yordidev.finpay.application.dto.response.TransactionResponse;
import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.domain.model.Transaction;
import org.springframework.stereotype.Component;

@Component
public class ApiDtoMapper {

    public PaymentResponse toResponse(Payment payment) {
        return PaymentResponse.builder()
                .referenceId(payment.getReferenceId())
                .merchantId(payment.getMerchantId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .description(payment.getDescription())
                .qrCode(payment.getQrCode())
                .status(payment.getStatus())
                .createdBy(payment.getCreatedBy())
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .expiresAt(payment.getExpiresAt())
                .build();
    }

    public TransactionResponse toResponse(Transaction transaction, String paymentReferenceId) {
        return TransactionResponse.builder()
                .id(transaction.getId())
                .paymentReferenceId(paymentReferenceId)
                .gatewayTransactionId(transaction.getGatewayTransactionId())
                .amount(transaction.getAmount())
                .status(transaction.getStatus())
                .gatewayResponseCode(transaction.getGatewayResponseCode())
                .gatewayResponseMessage(transaction.getGatewayResponseMessage())
                .processedAt(transaction.getProcessedAt())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}

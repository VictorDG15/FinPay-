package com.yordidev.finpay.infrastructure.gateway;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Random;
import java.util.UUID;

import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.domain.port.in.PaymentGatewayPort;
import com.yordidev.finpay.infrastructure.gateway.dto.GatewayRequest;
import com.yordidev.finpay.infrastructure.gateway.dto.GatewayResponse;


@Slf4j
@Component
public class NiubizGatewayAdapter implements PaymentGatewayPort {

    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999.99");
    private static final Random RANDOM = new Random();

    @Value("${app.gateway.mock.rejection-rate:0.10}")
    private double rejectionRate;

    @Override
    public GatewayResponse charge(Payment payment) {
        GatewayRequest request = buildRequest(payment);
        log.info("[NIUBIZ_GATEWAY] Sending charge request | refId={} amount={} {}",
                request.getReferenceId(), request.getAmount(), request.getCurrency());

        // Simulate network latency (50-200ms)
        simulateLatency();

        String gatewayTxId = "NB-" + UUID.randomUUID().toString().substring(0, 12).toUpperCase();

        if (request.getAmount().compareTo(MAX_AMOUNT) > 0) {
            log.warn("[NIUBIZ_GATEWAY] Amount exceeds limit | refId={} amount={}", request.getReferenceId(), request.getAmount());
            return GatewayResponse.rejected(gatewayTxId, "51", "Insufficient funds or limit exceeded");
        }

        if (RANDOM.nextDouble() < rejectionRate) {
            String[] codes    = {"05", "14", "54", "57"};
            String[] messages = {"Do not honor", "Invalid card number", "Expired card", "Transaction not permitted"};
            int idx = RANDOM.nextInt(codes.length);
            log.warn("[NIUBIZ_GATEWAY] Random rejection | refId={} code={}", request.getReferenceId(), codes[idx]);
            return GatewayResponse.rejected(gatewayTxId, codes[idx], messages[idx]);
        }

        log.info("[NIUBIZ_GATEWAY] Charge approved | refId={} gatewayTxId={}", request.getReferenceId(), gatewayTxId);
        return GatewayResponse.approved(gatewayTxId);
    }

    private GatewayRequest buildRequest(Payment payment) {
        return GatewayRequest.builder()
                .merchantId(String.valueOf(payment.getMerchantId()))
                .referenceId(payment.getReferenceId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .description(payment.getDescription())
                .qrToken(payment.getQrCode())
                .build();
    }

    private void simulateLatency() {
        try {
            Thread.sleep(50 + RANDOM.nextInt(150));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

package com.yordidev.finpay.domain.port.in;

import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.infrastructure.gateway.dto.GatewayResponse;


public interface PaymentGatewayPort {

    GatewayResponse charge(Payment payment);
}

package com.yordidev.finpay.infrastructure.gateway.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;


@Data
@Builder
public class GatewayRequest {
    private String  merchantId;
    private String  referenceId;
    private BigDecimal amount;
    private String  currency;
    private String  description;
    private String  qrToken;
}

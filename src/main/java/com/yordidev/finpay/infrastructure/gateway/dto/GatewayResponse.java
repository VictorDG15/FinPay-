package com.yordidev.finpay.infrastructure.gateway.dto;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class GatewayResponse {

    private String  gatewayTransactionId;
    private String  responseCode;
    private String  responseMessage;
    private boolean approved;

    public static GatewayResponse approved(String gatewayTxId) {
        return GatewayResponse.builder()
                .gatewayTransactionId(gatewayTxId)
                .responseCode("00")
                .responseMessage("Transaction approved")
                .approved(true)
                .build();
    }

    public static GatewayResponse rejected(String gatewayTxId, String code, String message) {
        return GatewayResponse.builder()
                .gatewayTransactionId(gatewayTxId)
                .responseCode(code)
                .responseMessage(message)
                .approved(false)
                .build();
    }
}

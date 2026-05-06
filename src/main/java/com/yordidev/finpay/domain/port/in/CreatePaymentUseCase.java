package com.yordidev.finpay.domain.port.in;

import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.application.dto.request.CreatePaymentRequest;


public interface CreatePaymentUseCase {

    /**
     *
     * @param request   payment creation parameters
     * @param createdBy username of the authenticated user initiating the payment
     * @return the newly created {@link Payment} domain model
     */
    Payment execute(CreatePaymentRequest request, String createdBy);
}

package com.yordidev.finpay.domain.port.in;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.yordidev.finpay.domain.model.Payment;

public interface GetPaymentUseCase {

    /**
     * Retrieves a single payment by its public reference ID.
     *
     * @param referenceId the UUID string exposed in the API
     * @return the matching {@link Payment} domain model
     * @throws com.finpay.qrgateway.domain.exception.PaymentNotFoundException if not found
     */
    Payment getByReferenceId(String referenceId);

    /**
     * Retrieves a paginated list of all payments.
     *
     * @param pageable pagination and sorting parameters
     * @return a page of {@link Payment} domain models
     */
    Page<Payment> getAll(Pageable pageable);

    /**
     * Retrieves all payments belonging to a specific merchant.
     *
     * @param merchantId the merchant's internal ID
     * @param pageable   pagination parameters
     * @return a page of {@link Payment} domain models
     */
    Page<Payment> getAllByMerchant(Long merchantId, Pageable pageable);
}
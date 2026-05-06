package com.yordidev.finpay.infrastructure.web.controller;

import com.yordidev.finpay.application.dto.request.CreatePaymentRequest;
import com.yordidev.finpay.application.dto.response.ApiResponse;
import com.yordidev.finpay.application.dto.response.PaymentResponse;
import com.yordidev.finpay.application.dto.response.TransactionResponse;
import com.yordidev.finpay.application.mapper.ApiDtoMapper;
import com.yordidev.finpay.domain.model.Payment;
import com.yordidev.finpay.domain.model.Transaction;
import com.yordidev.finpay.domain.port.in.CreatePaymentUseCase;
import com.yordidev.finpay.domain.port.in.GetPaymentUseCase;
import com.yordidev.finpay.domain.port.in.ProcessTransactionUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
@Tag(name = "Payments", description = "QR payment creation, lookup and processing")
public class PaymentController {

    private final CreatePaymentUseCase createPaymentUseCase;
    private final GetPaymentUseCase getPaymentUseCase;
    private final ProcessTransactionUseCase processTransactionUseCase;
    private final ApiDtoMapper mapper;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create a QR payment")
    public ApiResponse<PaymentResponse> create(
            @Valid @RequestBody CreatePaymentRequest request,
            @RequestHeader(name = "X-User", defaultValue = "portfolio-demo") String createdBy) {
        Payment payment = createPaymentUseCase.execute(request, createdBy);
        return ApiResponse.success(mapper.toResponse(payment), "Payment created successfully");
    }

    @GetMapping("/{referenceId}")
    @Operation(summary = "Get a payment by public reference")
    public ApiResponse<PaymentResponse> getByReferenceId(@PathVariable String referenceId) {
        Payment payment = getPaymentUseCase.getByReferenceId(referenceId);
        return ApiResponse.success(mapper.toResponse(payment), "Payment retrieved successfully");
    }

    @GetMapping
    @Operation(summary = "List payments with pagination")
    public ApiResponse<Page<PaymentResponse>> list(@PageableDefault(size = 20, sort = "createdAt") Pageable pageable) {
        Page<PaymentResponse> payments = getPaymentUseCase.getAll(pageable).map(mapper::toResponse);
        return ApiResponse.success(payments, "Payments retrieved successfully");
    }

    @GetMapping("/merchant/{merchantId}")
    @Operation(summary = "List payments for one merchant")
    public ApiResponse<Page<PaymentResponse>> listByMerchant(
            @PathVariable Long merchantId,
            @PageableDefault(size = 20, sort = "createdAt") Pageable pageable) {
        Page<PaymentResponse> payments = getPaymentUseCase.getAllByMerchant(merchantId, pageable).map(mapper::toResponse);
        return ApiResponse.success(payments, "Merchant payments retrieved successfully");
    }

    @PostMapping("/{referenceId}/process")
    @Operation(summary = "Process a pending payment through the simulated Niubiz gateway")
    public ApiResponse<TransactionResponse> process(@PathVariable String referenceId) {
        Transaction transaction = processTransactionUseCase.process(referenceId);
        return ApiResponse.success(mapper.toResponse(transaction, referenceId), "Payment processed successfully");
    }
}

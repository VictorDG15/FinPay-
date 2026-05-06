package com.yordidev.finpay.domain.port.in;

import com.yordidev.finpay.domain.model.Transaction;

public interface ProcessTransactionUseCase {

    Transaction process(String referenceId);
}
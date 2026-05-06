package com.yordidev.finpay.domain.port.in;


import java.util.List;
import java.util.Optional;

import com.yordidev.finpay.domain.model.Transaction;


public interface TransactionRepositoryPort {

    Transaction save(Transaction transaction);

    Optional<Transaction> findById(Long id);

    List<Transaction> findByPaymentId(Long paymentId);
}

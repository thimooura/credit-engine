package com.srm.credit_engine.domain.port;

import com.srm.credit_engine.domain.model.Transaction;

public interface TransactionRepositoryPort {
    void save(Transaction transaction);
}
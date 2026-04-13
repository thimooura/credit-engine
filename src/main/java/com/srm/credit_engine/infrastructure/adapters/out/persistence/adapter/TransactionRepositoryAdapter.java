package com.srm.credit_engine.infrastructure.adapters.out.persistence.adapter;

import com.srm.credit_engine.domain.model.Transaction;
import com.srm.credit_engine.domain.port.TransactionRepositoryPort;
import com.srm.credit_engine.infrastructure.adapters.out.persistence.mapper.TransactionMapper;
import com.srm.credit_engine.infrastructure.adapters.out.persistence.repository.TransactionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TransactionRepositoryAdapter implements TransactionRepositoryPort {

    private final TransactionJpaRepository repository;

    @Override
    public void save(Transaction transaction) {
        var entity = TransactionMapper.toEntity(transaction);
        repository.save(entity);
    }
}
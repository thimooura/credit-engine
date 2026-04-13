package com.srm.credit_engine.infrastructure.adapters.out.persistence.repository;

import com.srm.credit_engine.infrastructure.adapters.out.persistence.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransactionJpaRepository extends JpaRepository<TransactionEntity, UUID> {
}
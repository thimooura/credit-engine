package com.srm.credit_engine.infrastructure.adapters.out.persistence.mapper;

import com.srm.credit_engine.domain.model.Transaction;
import com.srm.credit_engine.infrastructure.adapters.out.persistence.entity.TransactionEntity;


public class TransactionMapper {

    public static TransactionEntity toEntity(Transaction transaction) {
        TransactionEntity entity = new TransactionEntity();

        entity.setId(transaction.getId());
        entity.setFaceValue(transaction.getFaceValue());
        entity.setPresentValue(transaction.getPresentValue());
        entity.setCurrency(transaction.getCurrency());
        entity.setAssetType(transaction.getAssetType());
        entity.setCreatedAt(transaction.getCreatedAt());
        entity.setSettlementDate(transaction.getSettlementDate());

        return entity;
    }

    public static Transaction toDomain(TransactionEntity entity) {
        return new Transaction(
                entity.getId(),
                entity.getFaceValue(),
                entity.getPresentValue(),
                entity.getCurrency(),
                entity.getAssetType(),
                entity.getCreatedAt(),
                entity.getSettlementDate()
        );
    }
}
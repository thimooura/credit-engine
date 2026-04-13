package com.srm.credit_engine.domain.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private UUID id;
    private BigDecimal faceValue;
    private BigDecimal presentValue;
    private Currency currency;
    private AssetType assetType;
    private LocalDateTime createdAt;
    private LocalDateTime settlementDate;

    public Transaction(UUID id,
                       BigDecimal faceValue,
                       BigDecimal presentValue,
                       Currency currency,
                       AssetType assetType,
                       LocalDateTime createdAt,
                       LocalDateTime settlementDate) {
        this.id = id;
        this.faceValue = faceValue;
        this.presentValue = presentValue;
        this.currency = currency;
        this.assetType = assetType;
        this.createdAt = createdAt;
        this.settlementDate = settlementDate;
    }

    public UUID getId() { return id; }
    public BigDecimal getFaceValue() { return faceValue; }
    public BigDecimal getPresentValue() { return presentValue; }
    public Currency getCurrency() { return currency; }
    public AssetType getAssetType() { return assetType; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getSettlementDate() { return settlementDate; }
}
package com.srm.credit_engine.infrastructure.adapters.in.web.dto;

import com.srm.credit_engine.domain.model.Currency;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class SettlementResponse {

    @Schema(example = "c1b2f3d4-5678-90ab-cdef-123456789000")
    private UUID id;

    @Schema(description = "Valor original informado", example = "1000.00")
    private BigDecimal faceValue;

    @Schema(description = "Valor calculado após deságio e câmbio", example = "950.00")
    private BigDecimal presentValue;

    @Schema(description = "Moeda do valor presente", example = "BRL")
    private Currency currency;

    @Schema(description = "Data projetada para a liquidação")
    private LocalDateTime settlementDate;

    @Schema(description = "Data em que o cálculo foi realizado")
    private LocalDateTime createdAt;

    public SettlementResponse(UUID id,
                              BigDecimal faceValue,
                              BigDecimal presentValue,
                              Currency currency,
                              LocalDateTime settlementDate,
                              LocalDateTime createdAt) {
        this.id = id;
        this.faceValue = faceValue;
        this.presentValue = presentValue;
        this.currency = currency;
        this.settlementDate = settlementDate;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public BigDecimal getFaceValue() { return faceValue; }
    public BigDecimal getPresentValue() { return presentValue; }
    public Currency getCurrency() { return currency; }
    public LocalDateTime getSettlementDate() { return settlementDate; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
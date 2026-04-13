package com.srm.credit_engine.infrastructure.adapters.in.web.dto;

import com.srm.credit_engine.domain.model.AssetType;
import com.srm.credit_engine.domain.model.Currency;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class SettlementRequest {

        @NotNull
        @Schema(example = "1000.00", description = "Valor nominal do título")
        private BigDecimal faceValue;

        @NotNull
        @Schema(example = "30", description = "Prazo em dias")
        private Integer termInDays;

        @NotNull
        @Schema(example = "FIXED_INCOME", description = "Tipo do ativo")
        private AssetType assetType;

        @NotNull
        @Schema(example = "USD", description = "Moeda de origem")
        private Currency fromCurrency;

        @NotNull
        @Schema(example = "BRL", description = "Moeda de destino")
        private Currency toCurrency;

        public BigDecimal getFaceValue() { return faceValue; }
        public void setFaceValue(BigDecimal faceValue) { this.faceValue = faceValue; }

        public Integer getTermInDays() { return termInDays; }
        public void setTermInDays(Integer termInDays) { this.termInDays = termInDays; }

        public AssetType getAssetType() { return assetType; }
        public void setAssetType(AssetType assetType) { this.assetType = assetType; }

        public Currency getFromCurrency() { return fromCurrency; }
        public void setFromCurrency(Currency fromCurrency) { this.fromCurrency = fromCurrency; }

        public Currency getToCurrency() { return toCurrency; }
        public void setToCurrency(Currency toCurrency) { this.toCurrency = toCurrency; }
}
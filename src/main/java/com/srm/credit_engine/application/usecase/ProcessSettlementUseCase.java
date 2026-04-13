package com.srm.credit_engine.application.usecase;

import com.srm.credit_engine.domain.model.*;
import com.srm.credit_engine.domain.port.*;
import com.srm.credit_engine.domain.strategy.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
public class ProcessSettlementUseCase {

    private final TransactionRepositoryPort repository;
    private final CurrencyExchangePort currencyPort;

    public ProcessSettlementUseCase(TransactionRepositoryPort repository,
                                    CurrencyExchangePort currencyPort) {
        this.repository = repository;
        this.currencyPort = currencyPort;
    }

    @Transactional
    public Transaction execute(BigDecimal faceValue,
                               AssetType assetType,
                               Currency fromCurrency,
                               Currency toCurrency,
                               int days) {

        log.info("Iniciando processamento de liquidação: Ativo={}, Valor={}, MoedaOrigem={}",
                assetType, faceValue, fromCurrency);

        PricingStrategy strategy = switch (assetType) {
            case DUPLICATA -> new DuplicataStrategy();
            case CHEQUE -> new ChequeStrategy();
        };

        BigDecimal presentValue = strategy.calculate(faceValue, days);

        if (fromCurrency != toCurrency) {
            BigDecimal rate = currencyPort.getExchangeRate(fromCurrency.name(), toCurrency.name());
            presentValue = presentValue.multiply(rate);
            log.debug("Conversão aplicada: Taxa de câmbio {} para {} é {}", fromCurrency, toCurrency, rate);
        }
        BigDecimal finalPresentValue = presentValue.setScale(2, RoundingMode.HALF_UP);

        Transaction transaction = new Transaction(
                UUID.randomUUID(),
                faceValue,
                finalPresentValue,
                toCurrency,
                assetType,
                LocalDateTime.now(),
                LocalDateTime.now().plusDays(days)
        );

        repository.save(transaction);

        log.info("Liquidação concluída com sucesso. ID Gerado: {} | Valor Presente: {}",
                transaction.getId(), finalPresentValue);

        return transaction;
    }
}
package com.srm.credit_engine.infrastructure.config;

import com.srm.credit_engine.application.usecase.ProcessSettlementUseCase;
import com.srm.credit_engine.domain.port.CurrencyExchangePort;
import com.srm.credit_engine.domain.port.TransactionRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public ProcessSettlementUseCase processSettlementUseCase(
            TransactionRepositoryPort repository,
            CurrencyExchangePort currencyPort) {

        return new ProcessSettlementUseCase(repository, currencyPort);
    }
}
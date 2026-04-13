package com.srm.credit_engine.infrastructure.adapters.out.external;

import com.srm.credit_engine.domain.port.CurrencyExchangePort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MockCurrencyAdapter implements CurrencyExchangePort {

    @Override
    public BigDecimal getExchangeRate(String from, String to) {

        if (from.equalsIgnoreCase(to)) return BigDecimal.ONE;

        return switch (from + "_" + to) {
            case "USD_BRL" -> new BigDecimal("5.10");
            case "BRL_USD" -> new BigDecimal("0.19");
            default -> throw new RuntimeException("Currency not supported");
        };
    }
}
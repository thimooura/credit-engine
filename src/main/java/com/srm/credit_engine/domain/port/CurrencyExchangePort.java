package com.srm.credit_engine.domain.port;

import java.math.BigDecimal;

public interface CurrencyExchangePort {

    BigDecimal getExchangeRate(String from, String to);
}
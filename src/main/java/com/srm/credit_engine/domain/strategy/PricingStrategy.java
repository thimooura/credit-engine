package com.srm.credit_engine.domain.strategy;

import java.math.BigDecimal;

public interface PricingStrategy {
    BigDecimal calculate(BigDecimal faceValue, int days);
}
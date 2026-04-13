package com.srm.credit_engine.domain.strategy;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class DuplicataStrategy implements PricingStrategy {
    private static final double MONTHLY_RATE = 0.015;

    @Override
    public BigDecimal calculate(BigDecimal faceValue, int days) {
        double t = days / 30.0;
        double pv = faceValue.doubleValue() / Math.pow(1 + MONTHLY_RATE, t);
        return BigDecimal.valueOf(pv).setScale(4, RoundingMode.HALF_UP);
    }
}
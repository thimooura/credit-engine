package com.srm.credit_engine.domain.valueobject;

import java.math.BigDecimal;

public class Rate {
    private final BigDecimal value;

    public Rate(BigDecimal value) {
        this.value = value;
    }

    public BigDecimal getValue() {
        return value;
    }
}

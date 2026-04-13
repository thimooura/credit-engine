package com.srm.credit_engine.domain.valueobject;

public class Term {
    private final int months;

    public Term(int months) {
        this.months = months;
    }

    public int getMonths() {
        return months;
    }
}

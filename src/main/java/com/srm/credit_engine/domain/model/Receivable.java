package com.srm.credit_engine.domain.model;

import com.srm.credit_engine.domain.valueobject.Money;
import com.srm.credit_engine.domain.valueobject.Rate;
import com.srm.credit_engine.domain.valueobject.Term;

public class Receivable {

    private final Money faceValue;
    private final Term term;
    private final Rate baseRate;
    private final ReceivableType type;

    public Receivable(Money faceValue, Term term, Rate baseRate, ReceivableType type) {
        this.faceValue = faceValue;
        this.term = term;
        this.baseRate = baseRate;
        this.type = type;
    }

    public Money getFaceValue() { return faceValue; }
    public Term getTerm() { return term; }
    public Rate getBaseRate() { return baseRate; }
    public ReceivableType getType() { return type; }
}

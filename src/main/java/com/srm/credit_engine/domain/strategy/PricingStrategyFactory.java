package com.srm.credit_engine.domain.strategy;

import com.srm.credit_engine.domain.model.AssetType;

public class PricingStrategyFactory {

    public static PricingStrategy getStrategy(AssetType type) {

        return switch (type) {
            case DUPLICATA -> new DuplicataStrategy();
            case CHEQUE -> new ChequeStrategy();
        };
    }
}
package com.srm.credit_engine.domain.strategy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.math.BigDecimal;
import java.math.RoundingMode;
import static org.assertj.core.api.Assertions.assertThat;

class PricingStrategyTest {

    private final DuplicataStrategy duplicataStrategy = new DuplicataStrategy();
    private final ChequeStrategy chequeStrategy = new ChequeStrategy();

    @ParameterizedTest
    @DisplayName("Deve calcular valor presente para Duplicata (Spread 1.5% a.m.)")
    @CsvSource({
            "1000.00, 30, 985.22",
            "5000.00, 60, 4853.31"
    })
    void testDuplicataStrategy(BigDecimal faceValue, int days, BigDecimal expected) {
        BigDecimal result = duplicataStrategy.calculate(faceValue, days)
                .setScale(2, RoundingMode.HALF_UP);
        assertThat(result).isEqualByComparingTo(expected);
    }

    @ParameterizedTest
    @DisplayName("Deve calcular valor presente para Cheque (Spread 2.5% a.m.)")
    @CsvSource({
            "1000.00, 30, 975.61",
            "5000.00, 15, 4938.65"
    })
    void testChequeStrategy(BigDecimal faceValue, int days, BigDecimal expected) {
        BigDecimal result = chequeStrategy.calculate(faceValue, days)
                .setScale(2, RoundingMode.HALF_UP);
        assertThat(result).isEqualByComparingTo(expected);
    }
}
package com.srm.credit_engine.application.usecase;

import com.srm.credit_engine.domain.model.*;
import com.srm.credit_engine.domain.port.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProcessSettlementUseCaseTest {

    @Mock
    private TransactionRepositoryPort repository;

    @Mock
    private CurrencyExchangePort currencyPort;

    @InjectMocks
    private ProcessSettlementUseCase useCase;

    @Test
    @DisplayName("Deve processar liquidação com sucesso sem necessidade de câmbio")
    void execute_Success_SameCurrency() {
        BigDecimal faceValue = new BigDecimal("1000.00");

        Transaction result = useCase.execute(faceValue, AssetType.CHEQUE, Currency.BRL, Currency.BRL, 30);

        assertThat(result).isNotNull();
        assertThat(result.getPresentValue()).isLessThan(faceValue);
        assertThat(result.getSettlementDate()).isAfter(LocalDateTime.now());

        verify(repository, times(1)).save(any(Transaction.class));
        verifyNoInteractions(currencyPort);
    }

    @Test
    @DisplayName("Deve chamar o porto de câmbio quando as moedas forem diferentes")
    void execute_Success_WithCurrencyExchange() {
        BigDecimal faceValue = new BigDecimal("100.00");
        BigDecimal exchangeRate = new BigDecimal("5.00");
        when(currencyPort.getExchangeRate("USD", "BRL")).thenReturn(exchangeRate);

        Transaction result = useCase.execute(faceValue, AssetType.DUPLICATA, Currency.USD, Currency.BRL, 10);

        assertThat(result.getCurrency()).isEqualTo(Currency.BRL);
        verify(currencyPort).getExchangeRate("USD", "BRL");
        verify(repository).save(any(Transaction.class));
    }
}
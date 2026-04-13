package com.srm.credit_engine.infrastructure.adapters.in.web.controller;

import com.srm.credit_engine.application.usecase.ProcessSettlementUseCase;
import com.srm.credit_engine.infrastructure.adapters.in.web.dto.SettlementRequest;
import com.srm.credit_engine.infrastructure.adapters.in.web.dto.SettlementResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/settlements")
@RequiredArgsConstructor
@Tag(name = "Settlement", description = "Motor de Liquidação de Crédito")
public class SettlementController {

    private final ProcessSettlementUseCase useCase;

    @Operation(
            summary = "Processar liquidação",
            description = "Calcula deságio, aplica câmbio e persiste a transação"
    )
    @PostMapping
    public ResponseEntity<SettlementResponse> create(
            @Valid @RequestBody SettlementRequest request
    ) {
        var transaction = useCase.execute(
                request.getFaceValue(),
                request.getAssetType(),
                request.getFromCurrency(),
                request.getToCurrency(),
                request.getTermInDays()
        );

        SettlementResponse response = new SettlementResponse(
                transaction.getId(),
                transaction.getFaceValue(),
                transaction.getPresentValue(),
                transaction.getCurrency(),
                transaction.getSettlementDate(),
                transaction.getCreatedAt()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
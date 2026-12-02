package com.tripsync.settlement.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateSettlementRequest(
        @NotNull
        Long payeeId,

        @NotNull
        @DecimalMin("0.00")
        @Digits(integer = 12,fraction = 2)
        BigDecimal amount,

        @Size(max = 500)
        String note
) {
}

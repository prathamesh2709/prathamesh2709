package com.tripsync.expense.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

//record are java feature that generates the getter,setter,equals and hascode override and etc.
public record ExpenseSplitRequest(
        @NotNull
        Long userId,

        @NotNull
        @DecimalMin("0.00")
        BigDecimal shareAmount
) {

}

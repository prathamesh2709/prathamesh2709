package com.tripsync.itinerary.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalTime;

public record CreateActivityRequest(

        @NotBlank(message = "Activity title is required")
        @Size(max = 150)
        String title,

        @Size(max = 1000)
        String description,

        @Size(max = 200)
        String location,

        @NotNull(message = "start time is required")
        LocalTime startTime,

        @NotNull(message = "end Time is required")
        LocalTime endTime,

        @PositiveOrZero(message = "Estimated cost cannot be zero")
        BigDecimal estimatedCost,

        @PositiveOrZero(message = "Display order cannot be zero")
        @Max(100) //Here @Size gives error
        Integer displayOrder

) {
}

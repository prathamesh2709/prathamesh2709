package com.tripsync.itinerary.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalTime;

public record UpdateActivityRequest(

        @NotNull(message = "Title cannot be null")
        @Size(max = 100)
        String title,

        @NotNull(message = "Decription time cannot be null")
        @Size(max = 1000)
        String description,

        @NotNull(message = "Location cannot be null")
        String location,

        @NotNull(message = "start time cannot be null")
        LocalTime startTime,

        @NotNull(message = "end time cannot be null")
        LocalTime endTime,

        @PositiveOrZero(message = "estimated cost cannot be zero")
        @Size(max = 1000)
        BigDecimal estimatedCost,

        @PositiveOrZero(message = "displayOrder cannot be negative")
        Integer displayOrder
) {
}

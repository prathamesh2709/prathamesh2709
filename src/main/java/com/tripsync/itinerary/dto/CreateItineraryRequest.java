package com.tripsync.itinerary.dto;

import com.tripsync.itinerary.entity.Itinerary;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateItineraryRequest(
        @NotNull(message = "Itinerary date is reuired")
        LocalDate date,

        @Size(max = 1000)
        String note
) {
}

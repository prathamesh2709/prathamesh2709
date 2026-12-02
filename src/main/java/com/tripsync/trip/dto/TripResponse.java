package com.tripsync.trip.dto;

import java.time.LocalDate;

public record TripResponse(

        Long id,
        String name,
        String destination,
        String description,
        LocalDate startDate,
        LocalDate endDate,
        Long ownerId,
        String ownerName
) {
}

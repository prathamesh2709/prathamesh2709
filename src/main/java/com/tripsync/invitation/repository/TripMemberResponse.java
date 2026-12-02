package com.tripsync.invitation.repository;

import com.tripsync.trip.entity.TripMemberRole;

public record TripMemberResponse(
        Long userId,
        String fullname,
        String email,
        TripMemberRole role,
        java.time.LocalDateTime joinedAt
) {
}

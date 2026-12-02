package com.tripsync.invitation.repository;

import com.tripsync.trip.entity.TripMemberRole;
import jakarta.validation.constraints.NotNull;

public record UpdateMemberRoleRequest(

        @NotNull(message = "Member Role is required")
        TripMemberRole role
) {
}

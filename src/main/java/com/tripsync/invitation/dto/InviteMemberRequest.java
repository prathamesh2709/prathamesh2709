package com.tripsync.invitation.dto;

import com.tripsync.trip.entity.TripMemberRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record InviteMemberRequest(

        @NotBlank(message = "Invity email is required")
        @Email(message = "Enter the valid email address")
        @Size(max = 100)
        String email,

        @NotNull(message = "Trip member role is required")
        TripMemberRole role

) {
}

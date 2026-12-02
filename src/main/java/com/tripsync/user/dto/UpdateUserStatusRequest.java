package com.tripsync.user.dto;

import com.tripsync.user.entity.AccountStatus;
import jakarta.validation.constraints.NotBlank;

public record UpdateUserStatusRequest(
        @NotBlank(message = "Account Status is required")
        AccountStatus status
) {
}

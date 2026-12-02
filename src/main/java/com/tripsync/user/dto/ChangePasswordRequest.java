package com.tripsync.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ChangePasswordRequest(
        @NotBlank(message = "current password required")
        String currentPassword,
        @NotBlank(message = "new password required")
        @Size(min = 8,max = 72,message = "Password must be between 8 and 72 character")
        String newPassword
) {
}

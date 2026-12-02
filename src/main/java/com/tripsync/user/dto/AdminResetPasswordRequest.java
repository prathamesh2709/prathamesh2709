package com.tripsync.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AdminResetPasswordRequest(

        @NotBlank(message = "password is required")
        @Size(min=8,max = 72,message = "password must be in 8 to 72 character")
        String newPassword
) {
}

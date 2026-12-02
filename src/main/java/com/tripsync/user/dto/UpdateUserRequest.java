package com.tripsync.user.dto;

import com.tripsync.user.entity.AccountStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserRequest(

        @NotBlank(message = "fullname is required")
        @Size(max = 100)
        String fullName,

        @NotBlank(message = "inavlid email format")
        @Size(max = 100)
        @Email(message = "invalid email format")
        String email


) {
}

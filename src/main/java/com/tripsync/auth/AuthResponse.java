package com.tripsync.auth;

public record AuthResponse(

        String accessToken,
        String tokenType,
        Long expiresIn
) {
}

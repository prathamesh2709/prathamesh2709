package com.tripsync.auth.controller;

import com.tripsync.auth.AuthResponse;
import com.tripsync.auth.LoginRequest;
import com.tripsync.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;


@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;


    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest loginRequest)
    {
        try {
            AuthResponse response =authService.login(loginRequest);
            return ResponseEntity.ok(response);

        }catch (AuthenticationException ex)
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invali email or password, or account is disabled");
        }
    }
}

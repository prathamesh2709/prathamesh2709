package com.tripsync.user.controller;


import com.tripsync.user.dto.*;
import com.tripsync.user.entity.AccountStatus;
import com.tripsync.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request)
    {
        UserResponse response = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<UserResponse> updateUserStatus(Long id, @Valid @RequestBody UpdateUserStatusRequest request)
    {
        return ResponseEntity.status(HttpStatus.OK)
                .body(userService.updateUserStatus(id,request.status()));
    }


    public ResponseEntity<Void> changePassword(@AuthenticationPrincipal UserDetails userDetails, @Valid ChangePasswordRequest request)
    {
        userService.changePassword(userDetails.getUsername(),request);
        return ResponseEntity.noContent().build();
    }
}

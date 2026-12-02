package com.tripsync.user.service;

import com.tripsync.user.dto.UserResponse;
import com.tripsync.user.entity.AccountStatus;
import com.tripsync.user.entity.Role;
import com.tripsync.user.entity.User;
import com.tripsync.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AdminBootstrapService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void createInitialadmin(String email,String password,String fullName)
    {
        if(email==null||email.isBlank())
        {
            throw new IllegalArgumentException("Admin Email is required");
        }
        if(password==null||password.isBlank())
        {
            throw new IllegalArgumentException("Admin password is required");
        }
        String normalizedEmail = email.trim().toLowerCase();

        if(fullName==null||fullName.isBlank())
        {
            throw new IllegalArgumentException("Full name is required for admin");
        }
        //var takes the datatype of the provided data and cannot be reinitilized with another datatype data.
        var existinguser = userRepository.findByEmail(email);

        if(existinguser.isPresent())
        {
            if(existinguser.get().getRole()!= Role.ADMIN)
            {
                throw new IllegalArgumentException("Email already already belongs to non adminn account"+" No Role change were made");
            }
            return;
        }

        User admin = new User();
        admin.setFullName(fullName);
        admin.setEmail(normalizedEmail);
        admin.setPasswordHash(passwordEncoder.encode(password));
        admin.setRole(Role.ADMIN);
        admin.setStatus(AccountStatus.ACTIVE);
        User savedUser = userRepository.save(admin);
    }

}

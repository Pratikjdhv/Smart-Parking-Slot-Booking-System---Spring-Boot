package com.SmartParking.smartparking.service;

import com.SmartParking.smartparking.dto.LoginRequest;
import com.SmartParking.smartparking.dto.RegisterRequest;
import com.SmartParking.smartparking.dto.UserResponse;
import com.SmartParking.smartparking.entity.User;
import com.SmartParking.smartparking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    // Constructor injection — final + @RequiredArgsConstructor
    private final UserRepository userRepository;

    // ─── REGISTER ──────────────────────────────────────────
    public UserResponse register(RegisterRequest request) {

        log.info("Registering user with email: {}",
                request.getEmail());

        // Step 1 — Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            log.warn("Email already exists: {}",
                    request.getEmail());
            throw new RuntimeException(
                    "Email already registered!");
        }

        // Step 2 — Build User entity from request DTO
        // NOTE: In Phase 2 we will hash password with BCrypt
        // For now storing plain text (will fix in Phase 2)
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(User.Role.USER)
                .build();

        // Step 3 — Save to database
        User savedUser = userRepository.save(user);
        log.info("User registered successfully with id: {}",
                savedUser.getId());

        // Step 4 — Convert to response DTO and return
        // (password NOT included in response)
        return UserResponse.fromEntity(savedUser);
    }

    // ─── LOGIN ─────────────────────────────────────────────
    public UserResponse login(LoginRequest request) {

        log.info("Login attempt for email: {}",
                request.getEmail());

        // Step 1 — Find user by email
        Optional<User> optionalUser = userRepository
                .findByEmail(request.getEmail());

        // Step 2 — Check if user exists
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();

            // Step 3 — Check password
            // NOTE: In Phase 2 we use BCrypt.matches()
            // For now plain text comparison
            if (!user.getPassword().equals(request.getPassword())) {
                throw new RuntimeException(
                        "Invalid password!");
            }

            log.info("Login successful for user: {}",
                    user.getId());

            // Step 4 — Return user info (no password)
            return UserResponse.fromEntity(user);
        } else {
            throw new RuntimeException("User not found!");
        }

    }

    // ─── GET USER BY ID ────────────────────────────────────
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "User not found with id: " + id));
        return UserResponse.fromEntity(user);
    }
}

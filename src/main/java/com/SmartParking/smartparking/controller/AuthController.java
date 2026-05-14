package com.SmartParking.smartparking.controller;

import com.SmartParking.smartparking.dto.ApiResponse;
import com.SmartParking.smartparking.dto.LoginRequest;
import com.SmartParking.smartparking.dto.RegisterRequest;
import com.SmartParking.smartparking.dto.UserResponse;
import com.SmartParking.smartparking.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final UserService userService;

    // ─── REGISTER ──────────────────────────────────────────
    // POST /api/auth/register
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(
            @RequestBody RegisterRequest request) {

        log.info("Register request received for: {}",
                request.getEmail());
        try {
            UserResponse response =
                    userService.register(request);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(ApiResponse.success(
                            "User registered successfully!",
                            response));

        } catch (RuntimeException e) {
            log.error("Registration failed: {}",
                    e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error(
                            e.getMessage()));
        }
    }

    // ─── LOGIN ─────────────────────────────────────────────
    // POST /api/auth/login
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<UserResponse>> login(
            @RequestBody LoginRequest request) {

        log.info("Login request for: {}",
                request.getEmail());
        try {
            UserResponse response =
                    userService.login(request);

            return ResponseEntity
                    .ok(ApiResponse.success(
                            "Login successful!",
                            response));

        } catch (RuntimeException e) {
            log.error("Login failed: {}",
                    e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(ApiResponse.error(
                            e.getMessage()));
        }
    }
}

package com.example.authservice.controller;

import com.example.authservice.service.AuthService;
import dto.auth.AuthResponseDTO;
import dto.auth.LoginRequestDTO;
import dto.auth.RegisterRequestDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import util.ApiResponse;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponseDTO>> register(
            @Valid @RequestBody RegisterRequestDTO request
    ) {
        AuthResponseDTO response = authService.register(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("User registered successfully", response));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponseDTO>> login(
            @Valid @RequestBody LoginRequestDTO request
    ) {
        AuthResponseDTO response = authService.login(request);
        return ResponseEntity
                .ok(ApiResponse.success("Login successful", response));
    }

    @GetMapping("/activation-key/{email}")
    public ResponseEntity<ApiResponse<String>> getActivationKey(@PathVariable String email) {
        String key = authService.getActivationKeyByEmail(email);
        return ResponseEntity.ok(ApiResponse.success(key));
    }
}

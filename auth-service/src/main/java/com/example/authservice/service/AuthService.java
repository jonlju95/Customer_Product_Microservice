package com.example.authservice.service;


import com.example.authservice.entity.ActivationKey;
import com.example.authservice.entity.Role;
import com.example.authservice.entity.User;
import com.example.authservice.repository.ActivationKeyRepository;
import com.example.authservice.repository.UserRepository;
import com.example.authservice.security.JwtUtil;
import dto.auth.AuthResponseDTO;
import dto.auth.LoginRequestDTO;
import dto.auth.RegisterRequestDTO;
import exception.BadRequestException;
import exception.ResourceNotFoundException;
import exception.UnauthorizedException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final ActivationKeyRepository activationKeyRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Transactional
    public AuthResponseDTO register(RegisterRequestDTO request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already in use");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .role(Role.USER)
                .build();

        userRepository.save(user);

        ActivationKey activationKey = ActivationKey.builder()
                .user(user)
                .keyValue(UUID.randomUUID().toString())
                .build();

        activationKeyRepository.save(activationKey);

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponseDTO(token, user.getEmail(), user.getRole().name());
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid password");
        }

        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
        return new AuthResponseDTO(token, user.getEmail(), user.getRole().name());
    }

    public String getActivationKeyByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return activationKeyRepository.findByUserAndUsedFalse(user)
                .map(ActivationKey::getKeyValue)
                .orElseThrow(() -> new ResourceNotFoundException("No active key found for user"));
    }
}

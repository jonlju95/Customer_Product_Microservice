package com.example.authservice.repository;

import com.example.authservice.entity.ActivationKey;
import com.example.authservice.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ActivationKeyRepository extends JpaRepository<ActivationKey, UUID> {
    Optional<ActivationKey> findByKeyValueAndUsedFalse(String keyValue);
    Optional<ActivationKey> findByUserAndUsedFalse(User user);
}

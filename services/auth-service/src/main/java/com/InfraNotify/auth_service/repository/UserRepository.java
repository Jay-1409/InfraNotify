package com.InfraNotify.auth_service.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.InfraNotify.auth_service.entity.AuthProvider;
import com.InfraNotify.auth_service.entity.User;

public interface UserRepository extends JpaRepository<User, UUID> {

	Optional<User> findByEmail(String email);

	boolean existsByEmail(String email);

	Optional<User> findByProviderAndProviderId(AuthProvider provider, String providerId);
}

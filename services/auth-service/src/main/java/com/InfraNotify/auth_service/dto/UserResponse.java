package com.InfraNotify.auth_service.dto;

import java.time.Instant;
import java.util.UUID;

import com.InfraNotify.auth_service.entity.AuthProvider;
import com.InfraNotify.auth_service.entity.User;

public record UserResponse(
		UUID id,
		String email,
		AuthProvider provider,
		String providerId,
		Instant createdAt
) {

	public static UserResponse from(User user) {
		return new UserResponse(
				user.getId(),
				user.getEmail(),
				user.getProvider(),
				user.getProviderId(),
				user.getCreatedAt()
		);
	}
}

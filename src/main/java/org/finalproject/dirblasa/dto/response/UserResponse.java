package org.finalproject.dirblasa.dto.response;

import org.finalproject.dirblasa.enums.UserRole;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String profilePhoto,
        String description,
        UserRole role,
        boolean enabled,
        LocalDateTime createdAt
) {
}

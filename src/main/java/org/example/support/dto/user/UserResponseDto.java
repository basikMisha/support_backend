package org.example.support.dto.user;

import org.example.support.entity.enums.Role;

public record UserResponseDto(
        Long id,
        String username,
        String email,
        String firstName,
        String lastName,
        Role role
) {
}

package org.example.support.dto.auth;

public record LoginResponseDto(
        String token,
        String tokenType,
        long expiresIn
) {
}

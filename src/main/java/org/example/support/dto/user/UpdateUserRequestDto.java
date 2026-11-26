package org.example.support.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateUserRequestDto(
        @NotBlank
        @Email
        @Size(max=255)
        String email,
        @Size(max=255)
        String firstName,
        @Size(max=255)
        String lastName
) {
}


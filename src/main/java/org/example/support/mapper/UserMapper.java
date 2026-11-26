package org.example.support.mapper;

import org.example.support.dto.user.CreateUserDto;
import org.example.support.dto.user.UserResponseDto;
import org.example.support.entity.User;
import org.example.support.entity.enums.Role;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserResponseDto toDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getRole()
        );
    }

    public User toEntity(CreateUserDto dto, Role role, String encodedPassword) {
        return new User(
                dto.username(),
                dto.email(),
                encodedPassword,
                dto.firstName(),
                dto.lastName(),
                role
        );
    }
}

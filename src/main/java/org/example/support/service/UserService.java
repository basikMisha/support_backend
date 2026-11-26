package org.example.support.service;

import org.example.support.dto.user.CreateUserDto;
import org.example.support.dto.user.UpdateUserRequestDto;
import org.example.support.dto.user.UserResponseDto;
import org.example.support.entity.User;
import org.example.support.entity.enums.Role;
import org.example.support.exception.ResourseAlreadyExistsException;
import org.example.support.exception.ResourseNotFoundException;
import org.example.support.mapper.UserMapper;
import org.example.support.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }
    @Transactional(readOnly = true)
    public Optional<UserResponseDto> findByUsername(String username) {
        return userRepository.findByUsername(username).map(userMapper::toDto);
    }

    @Transactional
    public UserResponseDto createSpecialist(CreateUserDto dto) {
        if(userRepository.existsByUsername(dto.username())) {
            throw new ResourseAlreadyExistsException("Username is already taken");
        }
        if(userRepository.existsByEmail(dto.email())) {
            throw new ResourseAlreadyExistsException("This email is already taken");
        }

        String encodedPassword = passwordEncoder.encode(dto.password());

        User user = userMapper.toEntity(dto, Role.SPECIALIST, encodedPassword);
        User savedUser = userRepository.save(user);

        return userMapper.toDto(savedUser);
    }

    @Transactional(readOnly = true)
    public UserResponseDto findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourseNotFoundException(
                        "User not found with id: " + id
                ));

        return userMapper.toDto(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .toList();
    }

    @Transactional
    public UserResponseDto updateUser(
            Long id,
            UpdateUserRequestDto dto
    ) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourseNotFoundException(
                        "User not found with id: " + id
                ));

        if (userRepository.existsByEmailAndIdNot(dto.email(), id)) {
            throw new ResourseAlreadyExistsException(
                    "Email is already taken"
            );
        }

        user.setEmail(dto.email());
        user.setFirstName(dto.firstName());
        user.setLastName(dto.lastName());

        return userMapper.toDto(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> findAllSpecialists() {
        return userRepository.findAllByRole(Role.SPECIALIST)
                .stream()
                .map(userMapper::toDto)
                .toList();
    }
}

package org.example.support.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.support.dto.user.CreateUserDto;
import org.example.support.dto.user.UserResponseDto;
import org.example.support.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/specialist")
    public UserResponseDto createSpecialist(@Valid @RequestBody CreateUserDto dto) {
        return userService.createSpecialist(dto);
    }

    @GetMapping("/specialists")
    public List<UserResponseDto> findAllSpecialists() {
        return userService.findAllSpecialists();
    }
}

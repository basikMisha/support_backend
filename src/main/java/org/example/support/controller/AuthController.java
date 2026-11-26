package org.example.support.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.support.dto.auth.LoginRequestDto;
import org.example.support.dto.auth.LoginResponseDto;
import org.example.support.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequestDto dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.username(), dto.password())
        );
        String token = jwtService.generateToken(authentication);
        return new LoginResponseDto(
                token,
                "Bearer",
                jwtService.getExpirationSeconds()
        );
    }
}

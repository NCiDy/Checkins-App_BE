package com.example.checkins.service;

import com.example.checkins.config.JwtProperties;
import com.example.checkins.dto.request.LoginRequest;
import com.example.checkins.dto.response.LoginResponse;
import com.example.checkins.entity.user.UserAuth;
import com.example.checkins.repository.UserAuthRepository;
import com.example.checkins.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserAuthRepository repository;

    private final JwtService jwtService;
    private final JwtProperties jwtProperties;
    private final UserRoleRepository userRoleRepository;
    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    /**
     * Login user and generate JWT token.
     *
     * @param request login request
     * @return LoginResponse
     */
    public LoginResponse login(LoginRequest request) {

        UserAuth auth = repository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException("Invalid email or password"));

        boolean matched = passwordEncoder.matches(
                request.getPassword(),
                auth.getPassword()
        );

        if (!matched) {
            throw new RuntimeException("Invalid email or password");
        }

        List<String> roles = userRoleRepository.findRoleCodesByUserId(auth.getUserId());

        String token = jwtService.generateToken(
                auth.getUserId(),
                auth.getEmail(),
                roles
        );

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .expiresIn(jwtProperties.getExpireSeconds() * 1000)
                .build();
    }
}

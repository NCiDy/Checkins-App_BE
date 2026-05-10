package com.example.checkins.service;

import com.example.checkins.config.JwtProperties;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class JwtService {

    private final JwtProperties jwtProperties;

    /**
     * Generate JWT token.
     *
     * @param userId user ID
     * @param email user email
     * @return JWT token
     */
    public String generateToken(Long userId, String email, List<String> roles) {

        Date now = new Date();
        Date expiredAt = new Date(now.getTime() + jwtProperties.getExpireSeconds() * 1000);

        return Jwts.builder()
                .setSubject(email)
                .claim("userId", userId)
                .claim("roles", roles)
                .setIssuedAt(now)
                .setExpiration(expiredAt)
                .signWith(
                        Keys.hmacShaKeyFor(
                                jwtProperties.getSecretKey()
                                        .getBytes(StandardCharsets.UTF_8)
                        ),
                        SignatureAlgorithm.HS256
                )
                .compact();
    }
}
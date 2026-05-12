package com.example.checkins.security;

import com.example.checkins.config.JwtProperties;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * JWT Authentication Filter
 *
 * Purpose:
 * - Intercepts every incoming HTTP request
 * - Extracts and validates JWT token from Authorization header
 * - If valid, sets authentication into Spring SecurityContext
 */
@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtProperties jwtProperties;

    /**
     * Main filter method executed for every request
     */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        /**
         * Step 1: Get Authorization header
         * Format: Bearer <JWT_TOKEN>
         */
        String header = request.getHeader("Authorization");
        // If no token is provided, continue filter chain
        if (header == null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }
        /**
         * Step 2: Extract JWT token
         */
        String token = header.substring(7);
        /**
         * Step 3: Parse and validate JWT token
         * - Verify signature
         * - Check expiration
         * - Extract claims (payload data)
         */
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(
                        Keys.hmacShaKeyFor(
                                jwtProperties.getSecretKey()
                                        .getBytes(StandardCharsets.UTF_8)
                        )
                )
                .build()
                .parseClaimsJws(token)
                .getBody();
        /**
         * Step 4: Extract user information from token
         */
        String email = claims.getSubject();
        List<String> roles = (List<String>) claims.get("roles");

        List<SimpleGrantedAuthority> authorities =
                roles.stream()
                        .map(SimpleGrantedAuthority::new)
                        .toList();
        /**
         * Step 5: Create Authentication object
         * This represents authenticated user in Spring Security
         */
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(
                        email,
                        null,
                        authorities
                );
        /**
         * Step 6: Store authentication in SecurityContext
         * This tells Spring that the user is authenticated
         */
        SecurityContextHolder.getContext().setAuthentication(auth);
        /**
         * Step 7: Continue request to next filter / controller
         */
        filterChain.doFilter(request, response);
    }
}

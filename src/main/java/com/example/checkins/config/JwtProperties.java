package com.example.checkins.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtProperties {
    /**
     * JWT secret key.
     */
    private String secretKey;

    /**
     * JWT expiration time in seconds.
     */
    private long expireSeconds;
}

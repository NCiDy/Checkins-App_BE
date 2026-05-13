package com.example.checkins.entity.user;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private int id;

    private String username;

    private String full_name;

    private String avatar_url;

    private String bio;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}

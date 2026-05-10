package com.example.checkins.entity.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private int id;

    private String username;

    private String fullName;

    private String avatarUrl;

    private String bio;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}

package com.example.checkins.dto.response;

import com.example.checkins.entity.user.User;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {
    private int id;

    private String username;

    private String full_name;

    private String avatar_url;

    private String bio;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public UserResponse(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.full_name = user.getFull_name();
        this.avatar_url = user.getAvatar_url();
        this.bio = user.getBio();
        this.createdAt = user.getCreatedAt();
        this.updatedAt = user.getUpdatedAt();
    }
}


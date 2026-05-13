package com.example.checkins.dto.request;

import com.example.checkins.entity.user.User;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class RegisterRequest {

    private String username;
    private String full_name;
    private String avatar_url;
    private String bio;

    private String email;
    private String password;
}

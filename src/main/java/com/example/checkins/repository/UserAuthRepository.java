package com.example.checkins.repository;

import com.example.checkins.entity.user.UserAuth;

import java.util.Optional;

public interface UserAuthRepository {

    Optional<UserAuth> findByEmail(String email);

    void insertAuth( int userId, String email, String password);
}

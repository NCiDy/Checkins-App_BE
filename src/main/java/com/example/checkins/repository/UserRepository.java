package com.example.checkins.repository;

import com.example.checkins.entity.user.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(int id);

    int insertUser(User user);
}

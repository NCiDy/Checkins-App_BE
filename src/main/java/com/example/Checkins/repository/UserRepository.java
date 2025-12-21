package com.example.Checkins.repository;

import com.example.Checkins.entity.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(int id);

}

package com.example.checkins.repository;

import com.example.checkins.entity.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(int id);

}

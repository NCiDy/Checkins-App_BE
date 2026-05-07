package main.java.com.example.Checkins.repository;

import main.java.com.example.Checkins.entity.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(int id);

}

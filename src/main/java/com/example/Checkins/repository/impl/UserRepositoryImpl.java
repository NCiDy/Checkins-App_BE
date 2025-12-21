package com.example.Checkins.repository.impl;

import com.example.Checkins.dao.UserDao;
import com.example.Checkins.entity.User;
import com.example.Checkins.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserDao userDao;

    public UserRepositoryImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public Optional<User> findById(int id) {
        return Optional.ofNullable(userDao.getUserById(id));
    }
}

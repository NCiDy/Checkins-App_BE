package com.example.checkins.repository.impl;

import com.example.checkins.dao.UserDao;
import com.example.checkins.entity.User;
import com.example.checkins.repository.UserRepository;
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

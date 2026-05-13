package com.example.checkins.repository.impl;

import com.example.checkins.dao.UserDao;
import com.example.checkins.entity.user.User;
import com.example.checkins.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final UserDao userDao;


    @Override
    public Optional<User> findById(int id) {
        return Optional.ofNullable(userDao.getUserById(id));
    }

    @Override
    public int insertUser(User user) {
        System.out.println("name = " + user);

        int result = userDao.insertUser(user);

        System.out.println("STEP 3 - DAO called BEFORE SQL");

        return result;
    }
}

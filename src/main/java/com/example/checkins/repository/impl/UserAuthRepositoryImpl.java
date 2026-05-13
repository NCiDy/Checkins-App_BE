package com.example.checkins.repository.impl;
import org.springframework.jdbc.core.JdbcTemplate;
import com.example.checkins.dao.UserAuthDao;
import com.example.checkins.entity.user.UserAuth;
import com.example.checkins.repository.UserAuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserAuthRepositoryImpl implements UserAuthRepository{

    private final UserAuthDao dao;
    private final JdbcTemplate jdbcTemplate;

    @Override
    public Optional<UserAuth> findByEmail(String email) {return Optional.ofNullable(dao.findByEmail(email));}

    @Override
    public void insertAuth(int userId, String email, String password )
    {
        dao.insertAuth( userId, email, password );
    }
}

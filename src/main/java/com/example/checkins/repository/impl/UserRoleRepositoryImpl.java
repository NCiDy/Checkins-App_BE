package com.example.checkins.repository.impl;

import com.example.checkins.dao.UserRoleDao;
import com.example.checkins.repository.UserRoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class UserRoleRepositoryImpl implements UserRoleRepository {

    private final UserRoleDao dao;

    @Override
    public List<String> findRoleCodesByUserId(Long userId) {
        return dao.findRoleCodesByUserId(userId);
    }
}

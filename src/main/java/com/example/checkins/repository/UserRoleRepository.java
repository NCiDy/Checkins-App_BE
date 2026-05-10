package com.example.checkins.repository;

import java.util.List;

/**
 * Repository for user role operations.
 */
public interface UserRoleRepository {

    /**
     * Find role codes by user ID.
     *
     * @param userId user ID
     * @return list of role codes
     */
    List<String> findRoleCodesByUserId(Long userId);
}

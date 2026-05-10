package com.example.checkins.dao;

import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlQuery;

import java.util.List;

@UseClasspathSqlLocator
public interface UserRoleDao {

    /**
     * Find role codes by user ID.
     *
     * @param userId user ID
     * @return role code list
     */
    @SqlQuery
    List<String> findRoleCodesByUserId(@Bind("userId") Long userId);
}

package com.example.checkins.dao;

import com.example.checkins.entity.user.UserAuth;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlQuery;

@UseClasspathSqlLocator
public interface UserAuthDao {

    /**
     * Find user auth by email.
     *
     * @param email user email
     * @return UserAuth
     */
    @SqlQuery
    @RegisterBeanMapper(UserAuth.class)
    UserAuth findByEmail(@Bind("email") String email);
}

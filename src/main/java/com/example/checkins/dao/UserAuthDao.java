package com.example.checkins.dao;

import com.example.checkins.entity.user.UserAuth;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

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

    @SqlUpdate
    void insertAuth(
            @Bind("userId") int userId,
            @Bind("email") String email,
            @Bind("password") String password
    );
}

package com.example.checkins.dao;


import com.example.checkins.entity.user.User;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlBatch;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import static java.lang.System.*;

@UseClasspathSqlLocator
public interface UserDao {

    @SqlQuery
    @RegisterBeanMapper(User.class)
    User getUserById(@Bind("id") int id);

    @SqlUpdate("insertUser")
    @GetGeneratedKeys("id")
    int insertUser(@BindBean User user);

}

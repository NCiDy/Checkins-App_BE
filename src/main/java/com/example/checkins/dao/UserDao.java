package com.example.checkins.dao;


import com.example.checkins.entity.user.User;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlQuery;

@UseClasspathSqlLocator
public interface UserDao {

    @SqlQuery
    @RegisterBeanMapper(User.class)
    User getUserById(@Bind("id") int id);

}

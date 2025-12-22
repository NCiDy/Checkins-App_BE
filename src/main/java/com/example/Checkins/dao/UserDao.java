package main.java.com.example.Checkins.dao;


import main.java.com.example.Checkins.entity.User;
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

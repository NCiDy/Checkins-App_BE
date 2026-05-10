package com.example.checkins.config;

import com.example.checkins.dao.ExpenseCategoryDao;
import com.example.checkins.dao.UserAuthDao;
import com.example.checkins.dao.UserDao;
import com.example.checkins.dao.UserRoleDao;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class JdbiConfig {

    @Bean
    public Jdbi jdbi(DataSource dataSource) {
        Jdbi jdbi = Jdbi.create(dataSource);
        jdbi.installPlugin(new SqlObjectPlugin());
        return jdbi;
    }

    @Bean
    public UserDao userDao(Jdbi jdbi) {
        return jdbi.onDemand(UserDao.class);
    }

    @Bean
    public ExpenseCategoryDao expenseCategoryDao(Jdbi jdbi) {
        return jdbi.onDemand(ExpenseCategoryDao.class);
    }

    @Bean
    public UserAuthDao userAuthDao(Jdbi jdbi) {
        return jdbi.onDemand(UserAuthDao.class);
    }

    @Bean
    public UserRoleDao userRoleDao(Jdbi jdbi) {
        return jdbi.onDemand(UserRoleDao.class);
    }

}




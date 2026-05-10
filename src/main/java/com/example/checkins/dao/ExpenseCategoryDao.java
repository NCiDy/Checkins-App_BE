package com.example.checkins.dao;

import com.example.checkins.entity.ExpenseCategory;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.locator.UseClasspathSqlLocator;
import org.jdbi.v3.sqlobject.statement.SqlQuery;

import java.util.List;

@UseClasspathSqlLocator
public interface ExpenseCategoryDao {
    /**
     * Find expense category by ID.
     *
     * @param id category ID
     * @return ExpenseCategory if found, null otherwise
     */
    @SqlQuery
    @RegisterBeanMapper(ExpenseCategory.class)
    ExpenseCategory findById(@Bind("id") Long id);

    /**
     * Get all active expense categories.
     * Only records with delete_flag = 0 will be returned.
     *
     * @return list of active ExpenseCategory
     */
    @SqlQuery
    @RegisterBeanMapper(ExpenseCategory.class)
    List<ExpenseCategory> findAllActive();

    /**
     * Search expense categories with optional keyword filter and pagination.
     *
     * Filter rules:
     * - keyword: search by code (nullable)
     * - limit: number of records per page
     * - offset: starting position
     *
     * @param keyword search keyword (nullable)
     * @param limit   max records per page
     * @param offset  pagination offset
     * @return list of matching ExpenseCategory
     */
    @SqlQuery
    @RegisterBeanMapper(ExpenseCategory.class)
    List<ExpenseCategory> search(
            @Bind("keyword") String keyword,
            @Bind("limit") int limit,
            @Bind("offset") int offset
    );

    /**
     * Count total records for pagination with optional keyword filter.
     *
     * @param keyword search keyword (nullable)
     * @return total number of matching records
     */
    @SqlQuery
    int count(@Bind("keyword") String keyword);
}

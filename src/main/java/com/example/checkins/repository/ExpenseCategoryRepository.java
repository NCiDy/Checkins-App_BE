package com.example.checkins.repository;

import com.example.checkins.entity.ExpenseCategory;

import java.util.List;
import java.util.Optional;

public interface ExpenseCategoryRepository {
    /**
     * Finds an expense category by its ID.
     *
     * @param id the category ID
     * @return an Optional containing the ExpenseCategory if found, otherwise empty
     */
    Optional<ExpenseCategory> findById(Long id);

    /**
     * Retrieves all active expense categories.
     * Only records with delete_flag = 0 are returned.
     *
     * @return list of active ExpenseCategory
     */
    List<ExpenseCategory> findAllActive();

    /**
     * Searches expense categories by keyword with pagination support.
     *
     * @param keyword search keyword for category code (nullable)
     * @param limit   maximum number of records per page
     * @param offset  starting position for pagination
     * @return list of matching ExpenseCategory
     */
    List<ExpenseCategory> search(String keyword, int limit, int offset);

    /**
     * Counts total expense categories matching the search condition.
     *
     * @param keyword search keyword for category code (nullable)
     * @return total number of matching records
     */
    int count(String keyword);
}

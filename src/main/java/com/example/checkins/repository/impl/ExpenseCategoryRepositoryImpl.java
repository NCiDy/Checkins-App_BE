package com.example.checkins.repository.impl;

import com.example.checkins.dao.ExpenseCategoryDao;
import com.example.checkins.entity.ExpenseCategory;
import com.example.checkins.repository.ExpenseCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ExpenseCategoryRepositoryImpl implements ExpenseCategoryRepository {
    private final ExpenseCategoryDao dao;

    /**
     * Finds an expense category by its ID.
     *
     * @param id the category ID
     * @return an Optional containing ExpenseCategory if found, otherwise empty
     */
    @Override
    public Optional<ExpenseCategory> findById(Long id) {
        return Optional.ofNullable(dao.findById(id));
    }

    /**
     * Retrieves all active expense categories.
     * Only records with delete_flag = 0 are returned.
     *
     * @return list of active ExpenseCategory
     */
    @Override
    public List<ExpenseCategory> findAllActive() {
        return dao.findAllActive();
    }

    /**
     * Searches expense categories with keyword filter and pagination.
     *
     * @param keyword search keyword (nullable)
     * @param limit   number of records per page
     * @param offset  pagination offset
     * @return list of matching ExpenseCategory
     */
    @Override
    public List<ExpenseCategory> search(String keyword, int limit, int offset) {
        return dao.search(keyword, limit, offset);
    }

    /**
     * Counts total records for pagination with optional keyword filter.
     *
     * @param keyword search keyword (nullable)
     * @return total number of matching records
     */
    @Override
    public int count(String keyword) {
        return dao.count(keyword);
    }
}

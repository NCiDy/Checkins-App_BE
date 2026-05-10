package com.example.checkins.service;

import com.example.checkins.entity.ExpenseCategory;
import com.example.checkins.repository.ExpenseCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseCategoryService {
    private final ExpenseCategoryRepository expenseCategoryRepository;

    /**
     * Find expense category by ID.
     *
     * @param id category ID
     * @return ExpenseCategory if found
     * @throws RuntimeException if not found
     */
    public ExpenseCategory findById(Long id) {
        return expenseCategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ExpenseCategory not found: " + id));
    }

    /**
     * Get all active expense categories.
     *
     * @return list of active ExpenseCategory
     */
    public List<ExpenseCategory> findAllActive() {
        return expenseCategoryRepository.findAllActive();
    }

    /**
     * Search expense categories with pagination.
     *
     * @param keyword search keyword (nullable)
     * @param page    page number (starts from 1)
     * @param size    page size
     * @return list of ExpenseCategory
     */
    public List<ExpenseCategory> search(String keyword, int page, int size) {
        int offset = (page - 1) * size;
        return expenseCategoryRepository.search(keyword, size, offset);
    }

    /**
     * Count total records for pagination.
     *
     * @param keyword search keyword (nullable)
     * @return total records
     */
    public int count(String keyword) {
        return expenseCategoryRepository.count(keyword);
    }
}

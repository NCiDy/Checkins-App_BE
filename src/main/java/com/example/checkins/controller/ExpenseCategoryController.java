package com.example.checkins.controller;

import com.example.checkins.dto.response.ExpenseCategoryResponse;
import com.example.checkins.entity.ExpenseCategory;
import com.example.checkins.service.ExpenseCategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin/expense-categories")
public class ExpenseCategoryController {
    private final ExpenseCategoryService service;

    /**
     * Get expense category by ID.
     *
     * @param id category ID
     * @return ExpenseCategoryResponse
     */
    @GetMapping("/{id}")
    public ExpenseCategoryResponse getById(@PathVariable Long id) {
        ExpenseCategory entity = service.findById(id);
        return ExpenseCategoryResponse.from(entity);
    }

    /**
     * Get all active expense categories.
     *
     * @return list of ExpenseCategoryResponse
     */
    @GetMapping
    public List<ExpenseCategoryResponse> getAllActive() {
        return service.findAllActive()
                .stream()
                .map(ExpenseCategoryResponse::from)
                .toList();
    }

    /**
     * Search expense categories with pagination.
     *
     * @param keyword optional search keyword
     * @param page    page number (default = 1)
     * @param size    page size (default = 10)
     * @return list of ExpenseCategoryResponse
     */
    @GetMapping("/search")
    public List<ExpenseCategoryResponse> search(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        List<ExpenseCategory> data = service.search(keyword, page, size);

        return data.stream()
                .map(ExpenseCategoryResponse::from)
                .toList();
    }

    /**
     * Count total records for pagination.
     *
     * @param keyword optional search keyword
     * @return total count
     */
    @GetMapping("/count")
    public int count(@RequestParam(required = false) String keyword) {
        return service.count(keyword);
    }
}

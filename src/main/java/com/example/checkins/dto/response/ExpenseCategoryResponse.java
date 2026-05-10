package com.example.checkins.dto.response;

import com.example.checkins.entity.ExpenseCategory;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExpenseCategoryResponse {

    private Long id;

    private String code;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private int deleteFlag;

    /**
     * Convert ExpenseCategory entity to Response DTO.
     *
     * @param entity ExpenseCategory from database
     * @return ExpenseCategoryResponse DTO
     */
    public static ExpenseCategoryResponse from(ExpenseCategory entity) {
        if (entity == null) return null;

        return ExpenseCategoryResponse.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .deleteFlag(entity.getDeleteFlag())
                .build();
    }
}

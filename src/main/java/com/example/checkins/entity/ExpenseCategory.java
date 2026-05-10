package com.example.checkins.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ExpenseCategory {
    private Long id;

    private String code;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    private int deleteFlag;
}

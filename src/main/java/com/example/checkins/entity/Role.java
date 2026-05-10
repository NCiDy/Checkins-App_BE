package com.example.checkins.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Role {

    private Long id;

    private String code;

    private String name;
}

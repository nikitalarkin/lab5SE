package com.example.applications.dto;

import lombok.Data;

@Data
public class CoursesDto {
    private Long id;
    private String name;
    private String description;
    private int price;
}

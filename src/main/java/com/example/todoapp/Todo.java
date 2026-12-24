package com.example.todoapp;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class Todo {

    private Long id;

    @NotBlank(message = "{error.title.required}")
    @Size(max = 255, message = "{error.title.size}")
    private String title;

    @Size(max = 255, message = "{error.detail.size}")
    private String detail;

    @NotBlank(message = "{error.category.required}")
    private String category;

    @NotNull(message = "{error.priority.required}")
    private Integer priority;

    private LocalDate dueDate;

    private Boolean completed;
    private LocalDateTime completedAt;
    private LocalDateTime deletedAt;
    private Boolean pinned;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

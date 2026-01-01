package com.example.demo.dto;

import jakarta.validation.constraints.NotEmpty;

public class CreateTodoRequest {
    @NotEmpty
    private String title;

    public String getTitle() {
        return title;
    }
}

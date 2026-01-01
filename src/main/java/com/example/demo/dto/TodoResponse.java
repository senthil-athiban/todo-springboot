package com.example.demo.dto;


import java.util.UUID;

public record TodoResponse(
        UUID id,
        String text,
        boolean completed
) {}


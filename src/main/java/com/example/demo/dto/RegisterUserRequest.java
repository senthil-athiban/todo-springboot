package com.example.demo.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;

public class RegisterUserRequest {
    @NotEmpty
    @Email
    private String email;

    @Min(value = 6)
    private String password;

    @NotEmpty
    private String name;

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }
}

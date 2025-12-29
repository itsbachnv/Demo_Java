package com.example.demologin.Dtos;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO class cho login request
 */
@Setter
@Getter
public class LoginRequest {
    // Getters and Setters
    private String username;
    private String password;

    public LoginRequest() {}

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

}

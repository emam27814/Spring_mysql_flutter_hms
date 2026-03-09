package com.example.SpringRestHospital.dtos;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;

    // Constructors
    public LoginRequest() {}

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

}

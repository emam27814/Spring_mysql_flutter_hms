package com.example.SpringRestHospital.dtos;

import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String password;
    private String fullName;
    private String email;
    private String phone;
}

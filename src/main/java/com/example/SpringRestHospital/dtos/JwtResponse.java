package com.example.SpringRestHospital.dtos;

import lombok.Data;

import java.util.List;

@Data
public class JwtResponse {
    private String token;
    private List<String> roles;

    public JwtResponse(String token, List<String> roles) {
        this.token = token;
        this.roles = roles;
    }

}

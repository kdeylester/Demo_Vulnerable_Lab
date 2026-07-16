package com.demo.lab.dto;

public record RegisterRequest(
        String username,
        String password,
        String role
) {

}

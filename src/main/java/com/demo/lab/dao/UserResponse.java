package com.demo.lab.dao;

public record UserResponse(
    Integer id,
    String username,
    String email,
    String role

) {

}

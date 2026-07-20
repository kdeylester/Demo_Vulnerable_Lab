package com.demo.lab.controller;

import com.demo.lab.dto.LoginRequest;
import com.demo.lab.dto.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.demo.lab.dao.UserResponse;
import com.demo.lab.service.UserService;

import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/users")
    List<UserResponse> getAllUsers() {
        return userService.getAllUsers();
    }

    @DeleteMapping("/users/delete/{id}")
    String deleteUser(@PathVariable("id") Integer id) {
        return userService.deleteUser(id);
    }


    // vulnerable endpoint
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        userService.registerUser(request);
        return ResponseEntity.ok("User registered successfully");
    }


    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(
            @RequestBody LoginRequest loginRequest,
            HttpServletRequest httpRequest) {
        return ResponseEntity.ok(userService.loginUser(loginRequest, httpRequest));
    }

}

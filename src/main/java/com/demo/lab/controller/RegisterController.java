package com.demo.lab.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.lab.dto.RegisterRequest;
import com.demo.lab.model.User;
import com.demo.lab.repository.UserRepository;
import com.demo.lab.service.UserService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/")
public class RegisterController {

    private final UserService userService;

    // vulnerable endpoint
    @PostMapping("register")
    public RegisterRequest register(
            @RequestBody RegisterRequest request) {

        return userService.registerUser(request);

    }

}

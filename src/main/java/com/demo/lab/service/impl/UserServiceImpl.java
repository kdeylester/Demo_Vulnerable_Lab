package com.demo.lab.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.demo.lab.dao.UserResponse;
import com.demo.lab.dto.LoginRequest;
import com.demo.lab.dto.RegisterRequest;
import com.demo.lab.model.User;
import com.demo.lab.repository.UserRepository;
import com.demo.lab.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream().map(
                user -> new UserResponse(user.getUsername(), user.getEmail(), user.getRole())).toList();

    }

    @Override
    public RegisterRequest registerUser(RegisterRequest request) {
        User user = new User();

        user.setUsername(request.username());

        user.setPassword(request.password());

        // vulnerable
        user.setRole(request.role());

        User savedUser = userRepository.save(user);

        return new RegisterRequest(
                savedUser.getUsername(),
                savedUser.getPassword(),
                savedUser.getRole());

    }

    @Override
    public LoginRequest loginUser(LoginRequest request) {

        return null;
        
    }

}

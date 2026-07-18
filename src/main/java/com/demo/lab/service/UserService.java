package com.demo.lab.service;

import java.util.List;


import com.demo.lab.dao.UserResponse;
import com.demo.lab.dto.LoginRequest;
import com.demo.lab.dto.RegisterRequest;

public interface UserService {

    List<UserResponse> getAllUsers();
    RegisterRequest registerUser(RegisterRequest request);
    LoginRequest loginUser(LoginRequest request);


}

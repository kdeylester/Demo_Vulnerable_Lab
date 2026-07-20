package com.demo.lab.service.impl;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;

import com.demo.lab.dao.UserResponse;
import com.demo.lab.dto.LoginRequest;
import com.demo.lab.dto.RegisterRequest;
import com.demo.lab.model.Role;
import com.demo.lab.model.User;
import com.demo.lab.repository.RoleRepository;
import com.demo.lab.repository.UserRepository;
import com.demo.lab.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;


    @Override
    public List<UserResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        return users.stream().map(
                user -> new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole().getName()))
                .toList();

    }

    @Override
    public RegisterRequest registerUser(RegisterRequest request) {
        User user = new User();

        user.setUsername(request.username());
        user.setPassword(passwordEncoder.encode(request.password()));
        /**
         * Vulnerable to Mass Assigment it something that it can't see by outside but we
         * allow it to create
         * below in our DTO we allow to set role inside register endpoint
         * To Fix Remove role from RegisterRequest and set it to default role in the
         * backend
         */

        String requestedRole = (request.role() == null || request.role().isBlank())
                ? "USER"
                : request.role();


        Role role = roleRepository.findByName(requestedRole);
        user.setRole(role);

        User savedUser = userRepository.save(user);

        return new RegisterRequest(
                savedUser.getUsername(),
                savedUser.getPassword(),
                savedUser.getRole().getName());

    }

    @Override
    public UserResponse loginUser(LoginRequest request, HttpServletRequest httpRequest) {

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
        }

        // Build an authenticated token and push it into the SecurityContext
        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        null,
                        List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().getName()))
                );

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(authToken);
        SecurityContextHolder.setContext(context);

        // Persist the SecurityContext into the HTTP session explicitly
        HttpSession session = httpRequest.getSession(true);
        session.setAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY, context);

        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole().getName()
        );
    }

    @Override
    public String deleteUser(Integer userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
        return "User deleted successfully";
    }

}

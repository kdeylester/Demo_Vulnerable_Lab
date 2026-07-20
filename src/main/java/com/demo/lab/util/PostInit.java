package com.demo.lab.util;

import java.util.List;

import org.springframework.stereotype.Component;

import com.demo.lab.model.Role;
import com.demo.lab.repository.RoleRepository;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PostInit {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void init() {
        if (roleRepository.count() == 0) {
            Role admin = new Role();
            admin.setName("ADMIN");

            Role user = new Role();
            user.setName("USER");

            roleRepository.saveAll(List.of(user, admin));
        }
    }

}

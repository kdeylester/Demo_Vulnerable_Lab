package com.demo.lab.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.demo.lab.model.Role;

public interface RoleRepository extends JpaRepository <Role, Integer> {

    Role findByName(String name);

}

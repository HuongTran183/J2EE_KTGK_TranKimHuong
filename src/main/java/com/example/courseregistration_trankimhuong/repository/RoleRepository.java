package com.example.courseregistration_trankimhuong.repository;

import com.example.courseregistration_trankimhuong.entity.Role;
import com.example.courseregistration_trankimhuong.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}


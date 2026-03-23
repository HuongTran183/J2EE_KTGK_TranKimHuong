package com.example.courseregistration_trankimhuong.repository;

import com.example.courseregistration_trankimhuong.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    @EntityGraph(attributePaths = "roles")
    Optional<Student> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}

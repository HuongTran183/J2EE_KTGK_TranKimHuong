package com.example.courseregistration_trankimhuong.repository;

import com.example.courseregistration_trankimhuong.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> findByName(String name);
}


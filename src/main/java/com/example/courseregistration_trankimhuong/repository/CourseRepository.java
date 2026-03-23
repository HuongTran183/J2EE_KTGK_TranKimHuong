package com.example.courseregistration_trankimhuong.repository;

import com.example.courseregistration_trankimhuong.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    Page<Course> findByNameContainingIgnoreCase(String keyword, Pageable pageable);
}

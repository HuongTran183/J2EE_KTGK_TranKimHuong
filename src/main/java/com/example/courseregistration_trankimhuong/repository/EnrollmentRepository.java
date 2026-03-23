package com.example.courseregistration_trankimhuong.repository;

import com.example.courseregistration_trankimhuong.entity.Enrollment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentStudentIdAndCourseId(Long studentId, Long courseId);

    List<Enrollment> findByStudentStudentId(Long studentId);

    @EntityGraph(attributePaths = "course")
    List<Enrollment> findByStudentStudentIdOrderByEnrollDateDesc(Long studentId);

    boolean existsByCourse_Id(Long courseId);
}

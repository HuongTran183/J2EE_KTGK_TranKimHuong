package com.example.courseregistration_trankimhuong.service;

import com.example.courseregistration_trankimhuong.entity.Course;
import com.example.courseregistration_trankimhuong.entity.Enrollment;
import com.example.courseregistration_trankimhuong.entity.Student;
import com.example.courseregistration_trankimhuong.repository.CourseRepository;
import com.example.courseregistration_trankimhuong.repository.EnrollmentRepository;
import com.example.courseregistration_trankimhuong.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Transactional
    public void enrollCourse(String username, Long courseId) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay sinh vien: " + username));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay hoc phan"));

        if (enrollmentRepository.existsByStudentStudentIdAndCourseId(student.getStudentId(), courseId)) {
            throw new IllegalStateException("Ban da dang ky hoc phan nay");
        }

        try {
            enrollmentRepository.save(new Enrollment(student, course, LocalDate.now()));
        } catch (DataIntegrityViolationException ex) {
            throw new IllegalStateException("Ban da dang ky hoc phan nay");
        }
    }

    @Transactional(readOnly = true)
    public List<Enrollment> getMyEnrollments(String username) {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay sinh vien: " + username));
        return enrollmentRepository.findByStudentStudentIdOrderByEnrollDateDesc(student.getStudentId());
    }
}


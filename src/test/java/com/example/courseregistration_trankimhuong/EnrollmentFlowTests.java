package com.example.courseregistration_trankimhuong;

import com.example.courseregistration_trankimhuong.entity.Course;
import com.example.courseregistration_trankimhuong.entity.Enrollment;
import com.example.courseregistration_trankimhuong.entity.Role;
import com.example.courseregistration_trankimhuong.entity.RoleName;
import com.example.courseregistration_trankimhuong.entity.Student;
import com.example.courseregistration_trankimhuong.repository.CourseRepository;
import com.example.courseregistration_trankimhuong.repository.EnrollmentRepository;
import com.example.courseregistration_trankimhuong.repository.RoleRepository;
import com.example.courseregistration_trankimhuong.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class EnrollmentFlowTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setupStudent() {
        Role studentRole = roleRepository.findByName(RoleName.STUDENT)
                .orElseThrow(() -> new IllegalStateException("Missing role STUDENT"));

        Student student = studentRepository.findByUsername("enroll_test").orElse(null);
        if (student == null) {
            student = new Student();
            student.setUsername("enroll_test");
            student.setEmail("enroll_test@example.com");
        }
        student.setPassword(passwordEncoder.encode("123456"));
        student.setRoles(new HashSet<>(Set.of(studentRole)));
        studentRepository.save(student);
    }

    @Test
    void studentCanEnrollCourse() throws Exception {
        Course course = courseRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new IllegalStateException("Missing seeded course"));

        mockMvc.perform(post("/enroll/{courseId}", course.getId())
                        .with(user("enroll_test").roles("STUDENT"))
                        .with(csrf()))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/home"));

        Student student = studentRepository.findByUsername("enroll_test").orElseThrow();
        List<Enrollment> enrollments = enrollmentRepository.findByStudentStudentId(student.getStudentId());
        assertFalse(enrollments.isEmpty());
    }
}


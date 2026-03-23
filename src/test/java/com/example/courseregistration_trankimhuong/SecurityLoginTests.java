package com.example.courseregistration_trankimhuong;

import com.example.courseregistration_trankimhuong.entity.Role;
import com.example.courseregistration_trankimhuong.entity.RoleName;
import com.example.courseregistration_trankimhuong.entity.Student;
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
import java.util.Set;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.unauthenticated;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SecurityLoginTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void setupLoginUser() {
        Role studentRole = roleRepository.findByName(RoleName.STUDENT)
                .orElseThrow(() -> new IllegalStateException("Missing role STUDENT"));

        Student student = studentRepository.findByUsername("login_test").orElse(null);
        if (student == null) {
            student = new Student();
            student.setUsername("login_test");
            student.setEmail("login_test@example.com");
        }

        student.setPassword(passwordEncoder.encode("123456"));
        student.setRoles(new HashSet<>(Set.of(studentRole)));
        studentRepository.save(student);
    }

    @Test
    void loginWithUsernamePasswordSuccess() throws Exception {
        mockMvc.perform(formLogin("/login").user("login_test").password("123456"))
                .andExpect(authenticated().withUsername("login_test"))
                .andExpect(redirectedUrl("/home"));
    }

    @Test
    void loginWithWrongPasswordFail() throws Exception {
        mockMvc.perform(formLogin("/login").user("login_test").password("wrong-password"))
                .andExpect(unauthenticated())
                .andExpect(redirectedUrl("/login?error=true"));
    }
}

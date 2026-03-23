package com.example.courseregistration_trankimhuong.service;

import com.example.courseregistration_trankimhuong.dto.RegisterForm;
import com.example.courseregistration_trankimhuong.entity.Role;
import com.example.courseregistration_trankimhuong.entity.RoleName;
import com.example.courseregistration_trankimhuong.entity.Student;
import com.example.courseregistration_trankimhuong.repository.RoleRepository;
import com.example.courseregistration_trankimhuong.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final StudentRepository studentRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void registerStudent(RegisterForm form) {
        String username = form.getUsername().trim();
        String email = form.getEmail().trim().toLowerCase();

        if (studentRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Username da ton tai");
        }
        if (studentRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email da ton tai");
        }

        Role studentRole = roleRepository.findByName(RoleName.STUDENT)
                .orElseThrow(() -> new IllegalStateException("Missing role STUDENT"));

        Student student = new Student();
        student.setUsername(username);
        student.setPassword(passwordEncoder.encode(form.getPassword()));
        student.setEmail(email);
        student.setRoles(new HashSet<>(Set.of(studentRole)));

        studentRepository.save(student);
    }
}

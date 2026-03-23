package com.example.courseregistration_trankimhuong.service;

import com.example.courseregistration_trankimhuong.entity.Role;
import com.example.courseregistration_trankimhuong.entity.Student;
import com.example.courseregistration_trankimhuong.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final StudentRepository studentRepository;

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Student student = studentRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Khong tim thay user: " + username));

        return new User(
                student.getUsername(),
                student.getPassword(),
                mapAuthorities(student)
        );
    }

    private Collection<? extends GrantedAuthority> mapAuthorities(Student student) {
        Collection<GrantedAuthority> authorities = new ArrayList<>();
        for (Role role : student.getRoles()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getName().name()));
        }
        return authorities;
    }
}

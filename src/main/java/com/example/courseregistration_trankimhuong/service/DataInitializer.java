package com.example.courseregistration_trankimhuong.service;

import com.example.courseregistration_trankimhuong.entity.Category;
import com.example.courseregistration_trankimhuong.entity.Course;
import com.example.courseregistration_trankimhuong.entity.Enrollment;
import com.example.courseregistration_trankimhuong.entity.Role;
import com.example.courseregistration_trankimhuong.entity.RoleName;
import com.example.courseregistration_trankimhuong.entity.Student;
import com.example.courseregistration_trankimhuong.repository.CategoryRepository;
import com.example.courseregistration_trankimhuong.repository.CourseRepository;
import com.example.courseregistration_trankimhuong.repository.EnrollmentRepository;
import com.example.courseregistration_trankimhuong.repository.RoleRepository;
import com.example.courseregistration_trankimhuong.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final RoleRepository roleRepository;
    private final CategoryRepository categoryRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        seedRoles();
        seedCategoriesAndCourses();
        seedStudentAndEnrollment();
    }

    private void seedRoles() {
        if (roleRepository.count() > 0) {
            return;
        }
        roleRepository.save(new Role(RoleName.ADMIN));
        roleRepository.save(new Role(RoleName.STUDENT));
    }

    private void seedCategoriesAndCourses() {
        if (categoryRepository.count() == 0) {
            categoryRepository.save(new Category("Cong nghe thong tin"));
            categoryRepository.save(new Category("Kinh te"));
            categoryRepository.save(new Category("Ngoai ngu"));
        }

        if (courseRepository.count() > 0) {
            return;
        }

        Category itCategory = categoryRepository.findByName("Cong nghe thong tin")
                .orElseThrow(() -> new IllegalStateException("Missing category Cong nghe thong tin"));
        Category economicsCategory = categoryRepository.findByName("Kinh te")
                .orElseThrow(() -> new IllegalStateException("Missing category Kinh te"));
        Category languageCategory = categoryRepository.findByName("Ngoai ngu")
                .orElseThrow(() -> new IllegalStateException("Missing category Ngoai ngu"));

        List<Course> courses = new ArrayList<>();
        courses.add(new Course("Lap trinh Java", "https://images.unsplash.com/photo-1515879218367-8466d910aaa4", 3, "Nguyen Van A", itCategory));
        courses.add(new Course("Cau truc du lieu va giai thuat", "https://images.unsplash.com/photo-1518770660439-4636190af475", 3, "Tran Thi B", itCategory));
        courses.add(new Course("Co so du lieu", "https://images.unsplash.com/photo-1544383835-bda2bc66a55d", 3, "Le Van C", itCategory));
        courses.add(new Course("He dieu hanh", "https://images.unsplash.com/photo-1484417894907-623942c8ee29", 3, "Pham Van D", itCategory));
        courses.add(new Course("Mang may tinh", "https://images.unsplash.com/photo-1519389950473-47ba0277781c", 3, "Do Thi E", itCategory));
        courses.add(new Course("Tri tue nhan tao", "https://images.unsplash.com/photo-1677442136019-21780ecad995", 3, "Hoang Van F", itCategory));
        courses.add(new Course("Kinh te vi mo", "https://images.unsplash.com/photo-1454165804606-c3d57bc86b40", 2, "Vu Thi G", economicsCategory));
        courses.add(new Course("Kinh te vi mo nang cao", "https://images.unsplash.com/photo-1554224155-8d04cb21cd6c", 2, "Bui Van H", economicsCategory));
        courses.add(new Course("Quan tri hoc", "https://images.unsplash.com/photo-1450101499163-c8848c66ca85", 2, "Tran Van I", economicsCategory));
        courses.add(new Course("Tieng Anh 1", "https://images.unsplash.com/photo-1434030216411-0b793f4b4173", 2, "Nguyen Thi K", languageCategory));
        courses.add(new Course("Tieng Anh 2", "https://images.unsplash.com/photo-1456324504439-367cee3b3c32", 2, "Le Thi L", languageCategory));
        courses.add(new Course("Giao tiep hoc thuat", "https://images.unsplash.com/photo-1522202176988-66273c2fd55f", 2, "Pham Thi M", languageCategory));

        courseRepository.saveAll(courses);
    }

    private void seedStudentAndEnrollment() {
        Role studentRole = roleRepository.findByName(RoleName.STUDENT)
                .orElseThrow(() -> new IllegalStateException("Missing role STUDENT"));
        Role adminRole = roleRepository.findByName(RoleName.ADMIN)
                .orElseThrow(() -> new IllegalStateException("Missing role ADMIN"));

        Student student = studentRepository.findByUsername("student01").orElse(null);
        if (student == null) {
            student = new Student();
            student.setUsername("student01");
            student.setEmail("student01@example.com");
        }
        student.setRoles(new HashSet<>(Set.of(studentRole)));
        student.setPassword(ensureEncoded(student.getPassword(), "123456"));
        studentRepository.save(student);

        Student admin = studentRepository.findByUsername("admin01").orElse(null);
        if (admin == null) {
            admin = new Student();
            admin.setUsername("admin01");
            admin.setEmail("admin01@example.com");
        }
        admin.setRoles(new HashSet<>(Set.of(adminRole)));
        admin.setPassword(ensureEncoded(admin.getPassword(), "123456"));
        studentRepository.save(admin);

        if (enrollmentRepository.count() > 0) {
            return;
        }

        Student firstStudent = studentRepository.findByUsername("student01")
                .orElseThrow(() -> new IllegalStateException("Missing demo student"));

        List<Course> courses = courseRepository.findAll(PageRequest.of(0, 2)).getContent();
        for (Course course : courses) {
            enrollmentRepository.save(new Enrollment(firstStudent, course, LocalDate.now()));
        }
    }

    private String ensureEncoded(String currentPassword, String fallbackRawPassword) {
        if (currentPassword == null || currentPassword.isBlank()) {
            return passwordEncoder.encode(fallbackRawPassword);
        }
        if (currentPassword.startsWith("$2a$") || currentPassword.startsWith("$2b$") || currentPassword.startsWith("$2y$")) {
            return currentPassword;
        }
        return passwordEncoder.encode(currentPassword);
    }
}

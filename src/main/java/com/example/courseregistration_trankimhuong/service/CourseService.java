package com.example.courseregistration_trankimhuong.service;

import com.example.courseregistration_trankimhuong.dto.CourseForm;
import com.example.courseregistration_trankimhuong.entity.Category;
import com.example.courseregistration_trankimhuong.entity.Course;
import com.example.courseregistration_trankimhuong.repository.CategoryRepository;
import com.example.courseregistration_trankimhuong.repository.CourseRepository;
import com.example.courseregistration_trankimhuong.repository.EnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final CategoryRepository categoryRepository;
    private final EnrollmentRepository enrollmentRepository;

    public Page<Course> getPagedCourses(int page, int size) {
        return getPagedCourses(null, page, size);
    }

    public Page<Course> getPagedCourses(String keyword, int page, int size) {
        int safePage = Math.max(page, 0);
        int safeSize = size <= 0 ? 5 : size;
        String normalizedKeyword = keyword == null ? "" : keyword.trim();

        Pageable pageable = PageRequest.of(safePage, safeSize, Sort.by("id").ascending());
        if (normalizedKeyword.isEmpty()) {
            return courseRepository.findAll(pageable);
        }
        return courseRepository.findByNameContainingIgnoreCase(normalizedKeyword, pageable);
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll(Sort.by("name").ascending());
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Khong tim thay hoc phan voi id: " + id));
    }

    @Transactional
    public void createCourse(CourseForm form) {
        Course course = new Course();
        applyForm(course, form);
        courseRepository.save(course);
    }

    @Transactional
    public void updateCourse(Long id, CourseForm form) {
        Course course = getCourseById(id);
        applyForm(course, form);
        courseRepository.save(course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        if (enrollmentRepository.existsByCourse_Id(id)) {
            throw new IllegalStateException("Khong the xoa hoc phan da co sinh vien dang ky");
        }
        courseRepository.delete(getCourseById(id));
    }

    private void applyForm(Course course, CourseForm form) {
        Category category = categoryRepository.findById(form.getCategoryId())
                .orElseThrow(() -> new IllegalArgumentException("Danh muc khong ton tai"));

        course.setName(form.getName().trim());
        course.setImage(form.getImage().trim());
        course.setCredits(form.getCredits());
        course.setLecturer(form.getLecturer().trim());
        course.setCategory(category);
    }
}

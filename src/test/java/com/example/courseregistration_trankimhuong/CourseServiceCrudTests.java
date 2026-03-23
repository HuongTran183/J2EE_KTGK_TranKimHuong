package com.example.courseregistration_trankimhuong;

import com.example.courseregistration_trankimhuong.dto.CourseForm;
import com.example.courseregistration_trankimhuong.entity.Category;
import com.example.courseregistration_trankimhuong.entity.Course;
import com.example.courseregistration_trankimhuong.repository.CategoryRepository;
import com.example.courseregistration_trankimhuong.repository.CourseRepository;
import com.example.courseregistration_trankimhuong.service.CourseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
class CourseServiceCrudTests {

    @Autowired
    private CourseService courseService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void createUpdateDeleteCourseWorks() {
        Category category = categoryRepository.findByName("Cong nghe thong tin")
                .orElseGet(() -> categoryRepository.save(new Category("Cong nghe thong tin")));

        CourseForm createForm = new CourseForm();
        createForm.setName("Kiem thu phan mem");
        createForm.setImage("https://example.com/test.jpg");
        createForm.setCredits(3);
        createForm.setLecturer("Giang vien test");
        createForm.setCategoryId(category.getId());

        courseService.createCourse(createForm);

        Optional<Course> createdOptional = courseRepository.findAll().stream()
                .filter(c -> "Kiem thu phan mem".equals(c.getName()))
                .findFirst();
        assertTrue(createdOptional.isPresent());

        Course created = createdOptional.get();
        CourseForm updateForm = new CourseForm();
        updateForm.setName("Kiem thu phan mem nang cao");
        updateForm.setImage("https://example.com/test-advanced.jpg");
        updateForm.setCredits(4);
        updateForm.setLecturer("Giang vien test 2");
        updateForm.setCategoryId(category.getId());

        courseService.updateCourse(created.getId(), updateForm);

        Course updated = courseRepository.findById(created.getId()).orElseThrow();
        assertEquals("Kiem thu phan mem nang cao", updated.getName());
        assertEquals(4, updated.getCredits());

        courseService.deleteCourse(created.getId());
        assertFalse(courseRepository.findById(created.getId()).isPresent());
    }
}


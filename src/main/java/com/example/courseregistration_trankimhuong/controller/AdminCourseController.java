package com.example.courseregistration_trankimhuong.controller;

import com.example.courseregistration_trankimhuong.dto.CourseForm;
import com.example.courseregistration_trankimhuong.entity.Course;
import com.example.courseregistration_trankimhuong.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/courses")
@RequiredArgsConstructor
public class AdminCourseController {

    private static final int PAGE_SIZE = 5;

    private final CourseService courseService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page, Model model) {
        Page<Course> coursePage = courseService.getPagedCourses(page, PAGE_SIZE);
        model.addAttribute("coursePage", coursePage);
        model.addAttribute("currentPage", coursePage.getNumber());
        return "admin/courses/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("courseForm", new CourseForm());
        bindFormMetadata(model, "Them hoc phan", "/admin/courses");
        return "admin/courses/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("courseForm") CourseForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            bindFormMetadata(model, "Them hoc phan", "/admin/courses");
            return "admin/courses/form";
        }

        try {
            courseService.createCourse(form);
            redirectAttributes.addFlashAttribute("successMessage", "Them hoc phan thanh cong");
            return "redirect:/admin/courses";
        } catch (IllegalArgumentException ex) {
            bindingResult.rejectValue("categoryId", "invalid", ex.getMessage());
            bindFormMetadata(model, "Them hoc phan", "/admin/courses");
            return "admin/courses/form";
        }
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Course course = courseService.getCourseById(id);
            CourseForm form = new CourseForm();
            form.setName(course.getName());
            form.setImage(course.getImage());
            form.setCredits(course.getCredits());
            form.setLecturer(course.getLecturer());
            if (course.getCategory() != null) {
                form.setCategoryId(course.getCategory().getId());
            }

            model.addAttribute("courseForm", form);
            bindFormMetadata(model, "Cap nhat hoc phan", "/admin/courses/" + id);
            return "admin/courses/form";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
            return "redirect:/admin/courses";
        }
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("courseForm") CourseForm form,
                         BindingResult bindingResult,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            bindFormMetadata(model, "Cap nhat hoc phan", "/admin/courses/" + id);
            return "admin/courses/form";
        }

        try {
            courseService.updateCourse(id, form);
            redirectAttributes.addFlashAttribute("successMessage", "Cap nhat hoc phan thanh cong");
            return "redirect:/admin/courses";
        } catch (IllegalArgumentException ex) {
            bindingResult.reject("updateError", ex.getMessage());
            bindFormMetadata(model, "Cap nhat hoc phan", "/admin/courses/" + id);
            return "admin/courses/form";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            courseService.deleteCourse(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xoa hoc phan thanh cong");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/admin/courses";
    }

    private void bindFormMetadata(Model model, String title, String action) {
        model.addAttribute("categories", courseService.getAllCategories());
        model.addAttribute("formTitle", title);
        model.addAttribute("formAction", action);
    }
}


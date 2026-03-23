package com.example.courseregistration_trankimhuong.controller;

import com.example.courseregistration_trankimhuong.entity.Course;
import com.example.courseregistration_trankimhuong.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private static final int PAGE_SIZE = 5;

    private final CourseService courseService;

    @GetMapping({"/", "/home", "/courses"})
    public String home(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "false") boolean logout,
                       Model model) {
        String normalizedKeyword = keyword == null ? "" : keyword.trim();
        Page<Course> coursePage = courseService.getPagedCourses(normalizedKeyword, page, PAGE_SIZE);

        model.addAttribute("coursePage", coursePage);
        model.addAttribute("currentPage", coursePage.getNumber());
        model.addAttribute("pageSize", PAGE_SIZE);
        model.addAttribute("keyword", normalizedKeyword);
        model.addAttribute("logout", logout);
        return "home";
    }
}

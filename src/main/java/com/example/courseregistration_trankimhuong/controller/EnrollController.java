package com.example.courseregistration_trankimhuong.controller;

import com.example.courseregistration_trankimhuong.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/enroll")
@RequiredArgsConstructor
public class EnrollController {

    private final EnrollmentService enrollmentService;

    @PostMapping("/{courseId}")
    public String enrollCourse(@PathVariable Long courseId,
                               @AuthenticationPrincipal UserDetails userDetails,
                               RedirectAttributes redirectAttributes) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        try {
            enrollmentService.enrollCourse(userDetails.getUsername(), courseId);
            redirectAttributes.addFlashAttribute("enrollSuccessMessage", "Dang ky hoc phan thanh cong");
        } catch (IllegalArgumentException | IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("enrollErrorMessage", ex.getMessage());
        }
        return "redirect:/home";
    }

    @GetMapping("/my")
    public String myEnrollments(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        if (userDetails == null) {
            return "redirect:/login";
        }

        model.addAttribute("enrollments", enrollmentService.getMyEnrollments(userDetails.getUsername()));
        return "enroll/my";
    }
}

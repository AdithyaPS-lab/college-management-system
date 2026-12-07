package com.college.management.controller;

import com.college.management.model.Course;
import com.college.management.repository.CourseRepository;
import com.college.management.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
public class WebController {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;

    public WebController(CourseRepository courseRepository, UserRepository userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());
        if (roles.contains("ROLE_ADMIN")) {
            return "redirect:/admin/dashboard";
        } else if (roles.contains("ROLE_FACULTY")) {
            return "redirect:/faculty/dashboard";
        }
        return "redirect:/student/dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("newCourse", new Course());
        return "admin/dashboard";
    }

    @PostMapping("/admin/courses")
    public String addCourse(@ModelAttribute Course newCourse) {
        courseRepository.save(newCourse);
        return "redirect:/admin/dashboard";
    }

    @PostMapping("/admin/courses/{id}/delete")
    public String deleteCourse(@PathVariable Long id) {
        courseRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/faculty/dashboard")
    public String facultyDashboard(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "faculty/dashboard";
    }

    @GetMapping("/student/dashboard")
    public String studentDashboard(Model model) {
        model.addAttribute("courses", courseRepository.findAll());
        return "student/dashboard";
    }
}
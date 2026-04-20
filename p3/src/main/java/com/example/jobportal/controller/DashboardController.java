package com.example.jobportal.controller;

import com.example.jobportal.entity.Role;
import com.example.jobportal.entity.User;
import com.example.jobportal.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final UserService userService;

    public DashboardController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {
        User user = userService.findByEmail(authentication.getName());
        if (user.getRole() == Role.ROLE_EMPLOYER) {
            return "redirect:/employer/dashboard";
        }
        if (user.getRole() == Role.ROLE_ADMIN) {
            return "redirect:/jobs";
        }
        return "redirect:/student/dashboard";
    }
}

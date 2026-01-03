package com.sample.Ship.controller;

import com.sample.Ship.model.User;
import com.sample.Ship.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ================= LOGIN =================
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    // ================= REGISTER =================
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(User.Role.CUSTOMER); // default role
        userRepository.save(user);
        return "redirect:/login";
    }

    // ================= ROLE BASED REDIRECTION =================
    @GetMapping("/dashboard")
    public String dashboardRedirect(Principal principal) {

        User user = userRepository
                .findByUsername(principal.getName())
                .orElseThrow();

        return switch (user.getRole()) {
            case ADMIN -> "redirect:/admin/dashboard";
            case CRUISE_MANAGER -> "redirect:/manager/dashboard";
            case CUSTOMER -> "redirect:/customer/dashboard";
        };
    }

    // ================= DASHBOARD PAGES =================
    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "dashboard-admin";
    }

    @GetMapping("/manager/dashboard")
    public String managerDashboard() {
        return "dashboard-manager";
    }

    @GetMapping("/customer/dashboard")
    public String customerDashboard() {
        return "dashboard-customer";
    }
}

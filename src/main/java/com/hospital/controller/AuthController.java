package com.hospital.controller;

import com.hospital.entity.User;
import com.hospital.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/custom-login")
    public String loginUser(@RequestParam String username,
                            @RequestParam String password,
                            Model model) {

        // Hardcoded logins (for testing)
        if ("doctor".equalsIgnoreCase(username) && "doctor123".equals(password)) {
            return "redirect:/doctor/dashboard";
        }
        if ("lab".equalsIgnoreCase(username) && "lab123".equals(password)) {
            return "redirect:/lab/dashboard";
        }
        if ("pharmacy".equalsIgnoreCase(username) && "pharmacy123".equals(password)) {
            return "redirect:/pharmacy/dashboard";
        }

        // Database users
        User user = userRepository.findByUsername(username).orElse(null);
        if (user == null) {
            model.addAttribute("error", "User not found!");
            return "login";
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            model.addAttribute("error", "Incorrect Password!");
            return "login";
        }

        // If everything is fine, Spring Security will handle redirection via CustomSuccessHandler
        return "redirect:/custom-login";   // Let Spring Security take over
    }

    @GetMapping("/dashboard")
    public String commonDashboard(Authentication auth, Model model) {
        // Optional: Add user info to model if needed
        return "dashboard";
    }
}
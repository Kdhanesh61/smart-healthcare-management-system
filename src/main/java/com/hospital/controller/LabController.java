package com.hospital.controller;

import com.hospital.entity.User;
import com.hospital.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/lab")
public class LabController {

    private final UserRepository userRepository;

    // Constructor Injection (Recommended)
    public LabController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/dashboard")
    public String labDashboard(Authentication authentication, Model model) {
        
        if (authentication != null) {
            User user = userRepository.findByUsername(authentication.getName()).orElse(null);
            model.addAttribute("user", user);
        }
        
        return "lab/dashboard";
    }
}
package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "HMS - Home");
        model.addAttribute("message", "Welcome to Hospital Management System");
        model.addAttribute("content", "index");
        return "layout";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("title", "HMS - About");
        model.addAttribute("content", "about");
        return "layout";
    }

    // Removed /dashboard from here to avoid conflict with AuthController
}
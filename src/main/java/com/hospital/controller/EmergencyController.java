package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/emergency")
public class EmergencyController {

    @GetMapping
    public String listCases(Model model) {
        model.addAttribute("title", "HMS - Emergency");
        model.addAttribute("content", "emergency/list");
        return "layout";
    }

    @GetMapping("/register")
    public String registerEmergency(Model model) {
        model.addAttribute("title", "HMS - Register Emergency Case");
        model.addAttribute("content", "emergency/register");
        return "layout";
    }

    @PostMapping("/register")
    public String saveEmergency(Model model) {
        model.addAttribute("success", "Emergency case registered successfully!");
        model.addAttribute("content", "emergency/register");
        return "layout";
    }
}
package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/departments")
public class DepartmentController {

    @GetMapping
    public String listDepartments(Model model) {
        model.addAttribute("title", "HMS - Departments");
        model.addAttribute("content", "departments/list");
        return "layout";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("title", "HMS - Add Department");
        model.addAttribute("content", "departments/add");
        return "layout";
    }

    @PostMapping("/add")
    public String addDepartment(Model model) {
        model.addAttribute("title", "HMS - Add Department");
        model.addAttribute("content", "departments/add");
        model.addAttribute("success", "Department added successfully!");
        return "layout";
    }
}
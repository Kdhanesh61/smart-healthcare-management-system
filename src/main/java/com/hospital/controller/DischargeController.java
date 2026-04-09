package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/discharge")
public class DischargeController {

    @GetMapping
    public String listDischarges(Model model) {
        model.addAttribute("title", "HMS - Patient Discharge");
        model.addAttribute("content", "discharge/list");
        return "layout";
    }

    @GetMapping("/add")
    public String showDischargeForm(Model model) {
        model.addAttribute("title", "HMS - Discharge Patient");
        model.addAttribute("content", "discharge/add");
        return "layout";
    }

    @PostMapping("/add")
    public String dischargePatient(Model model) {
        model.addAttribute("title", "HMS - Discharge Patient");
        model.addAttribute("content", "discharge/add");
        model.addAttribute("success", "Patient discharged successfully!");
        return "layout";
    }
}
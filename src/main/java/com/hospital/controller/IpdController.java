package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/ipd")
public class IpdController {

    @GetMapping
    public String listIpd(Model model) {
        model.addAttribute("title", "HMS - IPD (In-Patient)");
        model.addAttribute("content", "ipd/list");
        return "layout";
    }

    @GetMapping("/admit")
    public String showAdmitForm(Model model) {
        model.addAttribute("title", "HMS - Admit Patient");
        model.addAttribute("content", "ipd/admit");
        return "layout";
    }

    @PostMapping("/admit")
    public String admitPatient(Model model) {
        model.addAttribute("success", "Patient admitted to IPD successfully!");
        model.addAttribute("content", "ipd/admit");
        return "layout";
    }
}
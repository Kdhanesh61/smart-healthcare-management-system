package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bloodbank")
public class BloodBankController {

    @GetMapping
    public String listBloodStock(Model model) {
        model.addAttribute("title", "HMS - Blood Bank");
        model.addAttribute("content", "bloodbank/list");
        return "layout";
    }

    @GetMapping("/add")
    public String showAddStockForm(Model model) {
        model.addAttribute("title", "HMS - Add Blood Stock");
        model.addAttribute("content", "bloodbank/add");
        return "layout";
    }

    @PostMapping("/add")
    public String addBloodStock(Model model) {
        model.addAttribute("success", "Blood stock added successfully!");
        model.addAttribute("content", "bloodbank/add");
        return "layout";
    }
}
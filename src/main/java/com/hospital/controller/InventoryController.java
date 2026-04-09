package com.hospital.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @GetMapping
    public String stockList(Model model) {
        model.addAttribute("title", "HMS - Pharmacy Inventory");
        model.addAttribute("content", "inventory/list");
        return "layout";
    }

    @GetMapping("/add-stock")
    public String addStockForm(Model model) {
        model.addAttribute("title", "HMS - Add Stock");
        model.addAttribute("content", "inventory/add");
        return "layout";
    }

    @PostMapping("/add-stock")
    public String addStock(Model model) {
        model.addAttribute("success", "Stock added successfully!");
        model.addAttribute("content", "inventory/add");
        return "layout";
    }
}
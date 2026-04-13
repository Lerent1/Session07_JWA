package org.example.ss07.controller;

import org.example.ss07.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/dish")
public class DishController {

    @GetMapping("/")
    public String home() {
        return "profile"; // hoặc food-add
    }

    @ModelAttribute("categories")
    public List<String> categories() {
        return Arrays.asList("Khai vị", "Món chính", "Đồ uống", "Tráng miệng");
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @GetMapping("/edit")
    public String edit(Model model) {
        model.addAttribute("food", new Food("Trà sữa", 20000, "Đồ uống", ""));
        return "food-edit";
    }

    @GetMapping("/search")
    public String search() {
        return "food-search";
    }
}
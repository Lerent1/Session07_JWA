package org.example.ss07.controller;

import org.example.ss07.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.File;
import java.util.*;

@Controller
@RequestMapping("/food")
public class FoodController {

    private static List<Food> list = new ArrayList<>();
    private static final String PATH = "E:/RikkeiFood_Temp/";

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String add(
            @ModelAttribute Food food,
            @RequestParam("image") MultipartFile file,
            RedirectAttributes ra,
            Model model
    ) {

        if (file.isEmpty()) {
            model.addAttribute("error", "Chưa chọn ảnh!");
            return "food-add";
        }

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá >= 0");
            return "food-add";
        }

        try {
            File dir = new File(PATH);
            if (!dir.exists()) dir.mkdirs();

            String newName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            file.transferTo(new File(PATH + newName));

            food.setImagePath(newName);
            list.add(food);

            ra.addAttribute("id", list.size() - 1);
            ra.addFlashAttribute("success", "Thêm thành công!");

            return "redirect:/food/detail";

        } catch (Exception e) {
            model.addAttribute("error", "Lỗi upload!");
            return "food-add";
        }
    }

    @GetMapping("/detail")
    public String detail(@RequestParam("id") int id, Model model) {
        Food f = list.get(id);
        model.addAttribute("food", f);
        model.addAttribute("path", PATH + f.getImagePath());
        return "food-detail";
    }
}
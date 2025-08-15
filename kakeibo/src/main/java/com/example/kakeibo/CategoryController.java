package com.example.kakeibo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class CategoryController {
    @Autowired
    private CategoryRepository categoryRepo;

    @GetMapping("/categories")
    public String list(Model model) {
        model.addAttribute("categories", categoryRepo.findAll());
        model.addAttribute("category", new Category());
        return "categories";
    }

    @PostMapping("/categories/add")
    public String add(@ModelAttribute Category category) {
        categoryRepo.save(category);
        return "redirect:/categories";
    }

    @PostMapping("/categories/delete")
    public String delete(@RequestParam Long id) {
        categoryRepo.deleteById(id);
        return "redirect:/categories";
    }
    @GetMapping("/categories/edit")
    public String editForm(@RequestParam Long id, Model model) {
        Category category = categoryRepo.findById(id).orElseThrow();
        model.addAttribute("category", category);
        model.addAttribute("categories", categoryRepo.findAll());
        return "categories_edit";
    }

    @PostMapping("/categories/update")
    public String update(@ModelAttribute Category category) {
        categoryRepo.save(category);
        return "redirect:/categories";
    }

}


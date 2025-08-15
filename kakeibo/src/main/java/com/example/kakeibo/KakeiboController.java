package com.example.kakeibo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ArrayList;


@Controller
public class KakeiboController {
    @Autowired
    private KakeiboRepository repo;

    @GetMapping("/")
    public String list(
        @RequestParam(name = "category", required = false) String category,
        @RequestParam(name = "keyword", required = false) String keyword,
        Model model) {

        List<Kakeibo> list;

        if (category != null && !category.isEmpty()) {
            list = repo.findByCategoryContaining(category);
        } else if (keyword != null && !keyword.isEmpty()) {
            list = repo.findByMemoContaining(keyword);
        } else {
            list = repo.findAll();
        }

        // 合計金額・グラフ集計・家計簿リスト（ここは今までと同じ！）
        int totalAmount = list.stream().mapToInt(Kakeibo::getAmount).sum();
        model.addAttribute("totalAmount", totalAmount);

        Map<String, Integer> categoryMap = new LinkedHashMap<>();
        for (Kakeibo k : list) {
            String cat = k.getCategory();
            int amount = k.getAmount();
            categoryMap.put(cat, categoryMap.getOrDefault(cat, 0) + amount);
        }
        List<String> categoryNames = new ArrayList<>(categoryMap.keySet());
        List<Integer> categoryAmounts = new ArrayList<>(categoryMap.values());
        model.addAttribute("categoryNames", categoryNames);
        model.addAttribute("categoryAmounts", categoryAmounts);

        model.addAttribute("kakeibos", list);

        // 検索フォームの値を画面に返す（再描画時に値を保持したい場合）
        model.addAttribute("categoryValue", category);
        model.addAttribute("keywordValue", keyword);

        return "list";
    }


    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("kakeibo", new Kakeibo());
        
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Kakeibo kakeibo) {
        repo.save(kakeibo);
        return "redirect:/";
    }
}

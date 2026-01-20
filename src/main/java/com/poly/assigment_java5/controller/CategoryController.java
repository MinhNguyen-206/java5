package com.poly.assigment_java5.controller;

import com.poly.assigment_java5.dao.CategoryDAO;
import com.poly.assigment_java5.entity.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class CategoryController {

    @Autowired
    private CategoryDAO dao;

    @GetMapping("/category/index")
    public String index(Model model) {
        Category item = new Category();
        model.addAttribute("item", item);
        model.addAttribute("items", dao.findAll());
        return "admin";
    }

    @GetMapping("/category/edit/{id}")
    public String edit(Model model, @PathVariable("id") Integer id) {
        Category item = dao.findById(id).orElse(new Category());
        model.addAttribute("item", item);
        model.addAttribute("items", dao.findAll());
        return "admin";
    }

    @PostMapping("/category/create")
    public String create(@ModelAttribute Category item) {
        dao.save(item);
        return "redirect:/admin/category/index";
    }

    @PostMapping("/category/update")
    public String update(@ModelAttribute Category item) {
        dao.save(item);
        return "redirect:/admin/category/edit/" + item.getId();
    }

    @GetMapping("/category/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        dao.deleteById(id);
        return "redirect:/admin/category/index";
    }
}
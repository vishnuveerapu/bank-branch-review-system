package com.example.bankingjpa.web;

import com.example.bankingjpa.Model.Category;
import com.example.bankingjpa.Service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryService.createCategory(category.getName());
    }

    @GetMapping("/{id}")
    public Optional<Category> getCategoryById(@PathVariable int id) {
        return categoryService.findById(id);
    }

    @GetMapping("/name/{name}")
    public Optional<Category> getCategoryByName(@PathVariable String name) {
        return categoryService.findByName(name);
    }
}

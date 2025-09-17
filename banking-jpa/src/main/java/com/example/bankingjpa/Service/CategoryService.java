package com.example.bankingjpa.Service;

import com.example.bankingjpa.Model.Category;
import com.example.bankingjpa.Repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;

    @Autowired
    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public Category createCategory(String name) {
        return categoryRepository.save(new Category(name));
    }

    public Optional<Category> findById(int id) {
        return categoryRepository.findById(id);
    }

    public Optional<Category> findByName(String name) {
        return categoryRepository.findByName(name);
    }

    public long total() {
        return categoryRepository.count();
    }
}

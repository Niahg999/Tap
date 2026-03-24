package com.example.Tuan04.Service;

import com.example.Tuan04.Repository.CategoryRepository;
import com.example.Tuan04.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category get(int id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public Category findOrCreateByName(String name) {
        if (name == null || name.isBlank())
            return null; // Nếu null, Product validation sẽ bắt được
        return categoryRepository.findByName(name.trim())
                .orElseGet(() -> {
                    Category newCategory = new Category();
                    newCategory.setName(name.trim());
                    return categoryRepository.save(newCategory);
                });
    }

    public void add(Category newCategory) {
        categoryRepository.save(newCategory);
    }

    // Trong CategoryService.java
    public void update(Category category) {
        categoryRepository.save(category);
    }

    public void delete(int id) {
        categoryRepository.deleteById(id);
    }
}
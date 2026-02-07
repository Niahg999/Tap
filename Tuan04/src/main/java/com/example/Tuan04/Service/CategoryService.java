package com.example.Tuan04.Service;

import com.example.Tuan04.model.Category;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CategoryService {
    private List<Category> listCategory = new ArrayList<>();

    public List<Category> getAll() {
        return listCategory;
    }

    public Category get(int id) {
        return listCategory.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Category findByName(String name) {
        if (name == null || name.isBlank()) return null;
        return listCategory.stream()
                .filter(c -> name.trim().equalsIgnoreCase(c.getName()))
                .findFirst()
                .orElse(null);
    }

    /** Tìm category theo tên, nếu chưa có thì tạo mới. */
    public Category findOrCreateByName(String name) {
        if (name == null || name.isBlank()) return null;
        Category existing = findByName(name);
        if (existing != null) return existing;
        Category newCategory = new Category(0, name.trim());
        add(newCategory);
        return newCategory;
    }

    public void add(Category newCategory) {
        int maxId = listCategory.stream()
                .mapToInt(Category::getId)
                .max()
                .orElse(0);
        newCategory.setId(maxId + 1);
        listCategory.add(newCategory);
    }

    public void update(Category editCategory) {
        Category find = get(editCategory.getId());
        if (find != null) {
            find.setName(editCategory.getName());
        }
    }
}

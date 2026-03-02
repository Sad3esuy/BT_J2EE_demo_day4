package com.example.demoday4.service;

import com.example.demoday4.model.Category;
import com.example.demoday4.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.stream.IIOByteBuffer;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {
    List<Category> listCategory = new ArrayList<>(List.of(
            new Category(1, "Điện thoại"),
            new Category(2, "Laptop"),
            new Category(3, "Đồng hồ thông minh")
    ));

    public List<Category> getAllCategory() {
        return listCategory;
    }

    public Category getCategoryById(int id) {
        return listCategory.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }

    public void addCategory(Category category) {
        int maxId = listCategory.stream().mapToInt(Category::getId).max().orElse(0);
        category.setId(maxId + 1);
        listCategory.add(category);
    }

    public void updateCategory(Category editCategory) {
        Category category = getCategoryById(editCategory.getId());
        if (category != null) {
            category.setName(editCategory.getName());
        }
    }

    public void deleteCategory(int id) {
        listCategory.removeIf(c -> c.getId() == id);
    }
}

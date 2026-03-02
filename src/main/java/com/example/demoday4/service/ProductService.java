package com.example.demoday4.service;

import com.example.demoday4.model.Category;
import com.example.demoday4.model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductService {
    List<Product> listProduct = new ArrayList<>(List.of(
            new Product(1, "Iphone 14 Pro Max", 30000000, "iphone-14-pro-max.jpg", new Category(1, "Điện thoại")),
            new Product(2, "Samsung Galaxy S23 Ultra", 25000000, "samsung-galaxy-s23-ultra.jpg", new Category(1, "Điện thoại")),
            new Product(3, "MacBook Pro M2 Pro", 45000000, "macbook-pro-m2-pro.jpg", new Category(2, "Laptop")),
            new Product(4, "Dell XPS 13 Plus", 35000000, "dell-xps-13-plus.jpg", new Category(2, "Laptop")),
            new Product(5, "Apple Watch Series 8", 10000000, "apple-watch-series-8.jpg", new Category(3, "Đồng hồ thông minh")),
            new Product(6, "Samsung Galaxy Watch 5 Pro", 8000000, "samsung-galaxy-watch-5-pro.jpg", new Category(3, "Đồng hồ thông minh"))
    ));

    public List<Product> getAllProduct() {
        return listProduct;
    }

    public Product getProductById(int id) {
        return listProduct.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }

    public void addProduct(Product product) {
        int maxId = listProduct.stream().mapToInt(Product::getId).max().orElse(0);
        product.setId(maxId + 1);
        listProduct.add(product);
    }

    public void updateProduct(Product editProduct) {
        Product product = getProductById(editProduct.getId());
        if (product != null) {
            product.setName(editProduct.getName());
            product.setPrice(editProduct.getPrice());
            if(editProduct.getImage() != null) {
                product.setImage(editProduct.getImage());
            }
            product.setCategory(editProduct.getCategory());
        }
    }

    public void deleteProduct(int id) {
        listProduct.removeIf(p -> p.getId() == id);
    }

    public void updateProductImage(Product newProduct, MultipartFile imageFile) {
        String contentType = imageFile.getContentType();
        if (contentType != null && IllegalArgumentException.class.isAssignableFrom(contentType.getClass())) {
            throw new IllegalArgumentException("File phải là hình ảnh!");
        }
        if (imageFile != null && !imageFile.isEmpty()) {
            try{
                Path uploadDir = Paths.get("static/uploads");
                if (!Files.exists(uploadDir)) {
                    Files.createDirectories(uploadDir);
                }
                String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
                Path filePath = uploadDir.resolve(fileName);
                Files.copy(imageFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                newProduct.setImage(fileName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

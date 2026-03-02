package com.example.demoday4.controller;


import com.example.demoday4.model.Category;
import com.example.demoday4.model.Product;
import com.example.demoday4.service.CategoryService;
import com.example.demoday4.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String Index(Model model){
        model.addAttribute("listproduct", productService.getAllProduct());
        return "product/products";
    }

    @GetMapping("/create")
    public String addProduct(Model model){
        model.addAttribute("product", new Product(0, "", 0L, "", null)); // Adjusted to match expected arguments
        model.addAttribute("categories", categoryService.getAllCategory());
        return "product/create";
    }
    @PostMapping("/create")
    public String addProduct(@Valid @ModelAttribute("product") Product product, BindingResult result, @RequestParam("category.id") int categoryId, @RequestParam("imageProduct") MultipartFile imageProduct, Model model){
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategory());
            return "product/create";
        }
        productService.updateProductImage(product, imageProduct);
        Category selectedCategory = categoryService.getCategoryById(categoryId);
        product.setCategory(selectedCategory);
        productService.addProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String EditProduct(@PathVariable int id, Model model){
        Product product = productService.getProductById(id);

        if (product != null) {
            model.addAttribute("product", product);
            model.addAttribute("categories", categoryService.getAllCategory());
            return "product/edit";
        }
        return "error/404";
    }

    @PostMapping("/edit")
    public String EditProduct(@Valid Product product, BindingResult result, @RequestParam("category.id") int categoryId, @RequestParam("imageProduct") MultipartFile imageProduct, Model model){
        if (result.hasErrors()) {
            model.addAttribute("product", product);
            model.addAttribute("categories", categoryService.getAllCategory());
            return "product/edit";
        }
        if(imageProduct != null && !imageProduct.isEmpty()) {
            productService.updateProductImage(product, imageProduct);
        }

        Category selectedCategory = categoryService.getCategoryById(categoryId);
        product.setCategory(selectedCategory);
        productService.updateProduct(product);
        return "redirect:/products";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}

// Ensure views are properly configured
// Check if 'product/edit' and 'error/404' exist in the templates directory.

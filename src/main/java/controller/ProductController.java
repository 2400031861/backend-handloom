package com.example.handloom_backend.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.handloom_backend.model.Product;
import com.example.handloom_backend.service.ProductService;@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<Product> getAll() {
        return service.getAllProducts();
    }

    @PostMapping
    public Product add(@RequestBody Product product) {
        return service.addProduct(product);
    }

    // ✅ ADD THIS HERE
    @GetMapping("/test")
    public String test() {
        return "API WORKING";
    }
}
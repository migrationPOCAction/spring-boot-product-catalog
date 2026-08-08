package com.example.product.controller;

import org.springframework.web.bind.annotation.*;
import com.example.product.service.ProductService;
import org.springframework.http.ResponseEntity;
import javax.validation.Valid;
import com.example.product.model.Product;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@Valid @RequestBody Product product) {
        return ResponseEntity.ok(productService.createProduct(product));
    }
    // Other CRUD methods
}
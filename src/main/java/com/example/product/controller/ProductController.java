package com.example.product.controller;

import org.springframework.web.bind.annotation.*;
import com.example.product.service.ProductService;
import org.springframework.http.ResponseEntity;
import javax.validation.Valid;
import com.example.product.model.Product;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        Product product = productService.getProduct(id);
        return ResponseEntity.ok(product);
    }
    // Other methods...
}
package com.example.product.service;

import org.springframework.stereotype.Service;
import com.example.product.model.Product;

@Service
public class ProductService {

    public Product createProduct(Product product) {
        // Logics to save the product with inventory checks
        return product;
    }

    public boolean checkInventory(Long productId) {
        // Logic to check inventory
        return true;
    }
}
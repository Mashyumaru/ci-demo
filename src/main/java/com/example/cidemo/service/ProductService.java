package com.example.cidemo.service;

import com.example.cidemo.model.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product createProduct(Product product);
    Product updateProduct(Long id, Product product);
    void deleteProduct(Long id);
    List<Product> searchByName(String name);
    List<Product> getAvailableProducts();
}

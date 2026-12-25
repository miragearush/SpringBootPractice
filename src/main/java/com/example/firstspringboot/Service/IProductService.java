package com.example.firstspringboot.Service;

import com.example.firstspringboot.Entity.Product;

import java.util.List;

public interface IProductService {
    List<Product> getAllProducts();
    void addProduct(Product product);
}

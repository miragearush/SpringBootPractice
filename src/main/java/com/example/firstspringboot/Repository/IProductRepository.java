package com.example.firstspringboot.Repository;

import com.example.firstspringboot.Entity.Product;

import java.util.List;

public interface IProductRepository {
    List<Product> getAllProducts();
    void addProduct(Product product);
}

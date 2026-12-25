package com.example.firstspringboot.Service;

import com.example.firstspringboot.Entity.Product;
import com.example.firstspringboot.Repository.IProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService {

    @Autowired
    IProductRepository productRepository;

//    @Autowired
//    ProductService(IProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }

//    @Autowired
//    public void setProductRepository(IProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }

    /**
     *
     *
     * constructor inject
     * field injection
     * setter injection
     *
     */

    public List<Product> getAllProducts() {
        List<Product> productList =  productRepository.getAllProducts();
        return productList;
    }

    public void addProduct(Product product) {
        productRepository.addProduct(product);
    }
}
/**
 *
 * SOLID <- o ->open closed principle (open for extension closed for modification)
 */
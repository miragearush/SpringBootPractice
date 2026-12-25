package com.example.firstspringboot;

import com.example.firstspringboot.Entity.Product;
import com.example.firstspringboot.Service.IProductService;
import com.example.firstspringboot.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class FirstSpringBootApplication implements CommandLineRunner {

    @Autowired
    IProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(FirstSpringBootApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Product p1 = new Product();
        p1.setName("colgate");
        p1.setPrice(100.0);
        p1.setProductId(49);

        Product p2 = new Product();
        p2.setName("brush");
        p2.setPrice(60.0);
        p2.setProductId(51);

        productService.addProduct(p1);
        productService.addProduct(p2);

        List<Product> productList = productService.getAllProducts();

        for(Product product:productList) {
            System.out.println(product.getName());
        }

    }
}

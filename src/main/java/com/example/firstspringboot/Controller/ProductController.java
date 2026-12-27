package com.example.firstspringboot.Controller;

import com.example.firstspringboot.Entity.Product;
import com.example.firstspringboot.Repository.ProductRepository;
import com.example.firstspringboot.Service.IProductService;
import com.example.firstspringboot.Service.ProductService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Validated // to enable validation of the path variable
public class ProductController {
    @Autowired
    IProductService productService;

    @GetMapping("/product")
    ResponseEntity<List<Product>> getAllProduct() {

        return ResponseEntity.status(HttpStatus.OK)
                .body(productService.getAllProducts());
    }

    @PostMapping("/product")
    ResponseEntity<String> addNewProduct(@Valid @RequestBody Product product) {
        productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Sucessfully Added");
    }
    @GetMapping("/product/{chunmun}")
    ResponseEntity<Product> getProductById(@PathVariable
                                           @NotNull(message = "Id cannot be null")
                                           @Max(value=50)
                                           Integer chunmu) {
        // productRepository.findById(id);
        return null;
    }

}

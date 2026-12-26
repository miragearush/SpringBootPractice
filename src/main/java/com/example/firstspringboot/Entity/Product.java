package com.example.firstspringboot.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="product")
public class Product {
    @Id
    //@GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer productId;// product_id <-snake case

    @Column(name = "name")
    private String name;

    private Double price;

    public Integer getProductId() {
        return productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}

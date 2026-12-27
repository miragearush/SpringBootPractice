package com.example.firstspringboot.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name="product")
public class Product {
    @Id
    //@GeneratedValue(strategy=GenerationType.IDENTITY)
    @NotNull(message = "Id cannot be Null")
    private Integer productId;// product_id <-snake case

    @Column(name = "name")
    @NotBlank // not null + " "
    @NotEmpty // not null + ""
    @Size(min = 3,max = 50)
    private String name;

    @Min(value = 0,message = "Price cannot be negative")
    @Max(value=1000, message = "Price should be less than or equal to 1000")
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
/**
 * @Email - validation of email
 * @Past
 *
 */
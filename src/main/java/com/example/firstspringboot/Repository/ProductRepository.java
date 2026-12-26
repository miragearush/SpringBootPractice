package com.example.firstspringboot.Repository;

import com.example.firstspringboot.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Integer> {
    // derived query
    List<Product> findByName(String name);
    List<Product>findByName(Integer Id);

//    // jpql
//    @Query("select c.customerName from Customer c where c.customerId=101")
//    List<Product> getMyCustomorName(Integer id);

}

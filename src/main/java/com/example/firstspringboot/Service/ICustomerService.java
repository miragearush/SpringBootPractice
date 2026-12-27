package com.example.firstspringboot.Service;

import com.example.firstspringboot.Entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ICustomerService {
    void addCustomer(Customer customer);
    List<Customer>findAllCustomer();
    Page<Customer> findCustomerByPage(Pageable pageable);
    Customer findCustomerById(Integer id);
    void updateCustomer(Integer id,Customer customer);
    void deleteCustomer(Integer id);
}

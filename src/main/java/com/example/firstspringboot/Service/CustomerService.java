package com.example.firstspringboot.Service;

import com.example.firstspringboot.Entity.Customer;
import com.example.firstspringboot.Repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService implements ICustomerService{

    @Autowired
    CustomerRepository customerRepository;

    @Override
    public void addCustomer(Customer customer) {
        customerRepository.save(customer);
    }

    @Override
    public List<Customer> findAllCustomer() {
        return customerRepository.findAll();
    }

    @Override
    public Page<Customer> findCustomerByPage(Pageable pageable) {
        return customerRepository.findAll(pageable);
    }

    @Override
    public Customer findCustomerById(Integer id) {
        Optional<Customer> customer =  customerRepository.findById(id);
        if(customer.isPresent())
            return customer.get();
        return null;
    }

    @Override
    public void updateCustomer(Integer id, Customer customer) {
        Customer oldCustomer = customerRepository.findById(id).orElse(null);

        oldCustomer.setCustomerName(customer.getCustomerName());
        oldCustomer.setAddress(customer.getAddress());

        customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(Integer id) {
        customerRepository.delete(customerRepository.findById(id).get());
    }
}

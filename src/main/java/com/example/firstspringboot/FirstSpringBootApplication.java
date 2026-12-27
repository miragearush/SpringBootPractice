package com.example.firstspringboot;

import com.example.firstspringboot.Entity.Address;
import com.example.firstspringboot.Entity.Customer;
import com.example.firstspringboot.Entity.Product;
import com.example.firstspringboot.Service.ICustomerService;
import com.example.firstspringboot.Service.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootApplication
public class FirstSpringBootApplication implements CommandLineRunner {

    @Autowired
    IProductService productService;

    @Autowired
    ICustomerService customerService;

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

//        productService.addProduct(p1);
//        productService.addProduct(p2);

        List<Product> productList = productService.getAllProducts();

        Customer customer = new Customer();
        customer.setCustomerName("Arush");
        Address address1 = new Address();
        address1.setCity("Chappra");
        address1.setState("Bihar");
        address1.setPincode(851101);

        Address address2 = new Address();
        address2.setCity("Navalur");
        address2.setState("Chennai");
        address2.setPincode(54323);

        customer.setAddress(List.of(address1,address2));

//       customerService.addCustomer(customer);

        for(Product product:productList) {
            System.out.println(product.getName());
        }

//        List<Customer>customerList = customerService.findAllCustomer();
//        for(Customer cust:customerList) {
//            System.out.println(cust);
//        }

        Page<Customer> customerPage = customerService.findCustomerByPage(PageRequest.of(0,3,
                Sort.by("customerName").and(Sort.by("customerId").descending())));

        List<Customer> customerList = customerPage.getContent();
        for(Customer cust:customerList) {
            System.out.println(cust);
        }

    }
}

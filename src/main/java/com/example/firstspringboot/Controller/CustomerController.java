package com.example.firstspringboot.Controller;

import com.example.firstspringboot.Entity.Customer;
import com.example.firstspringboot.Service.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CustomerController {

    @Autowired
    ICustomerService customerService;

    @GetMapping
    String healthCheck() {
        return "Hello";
    }

    @GetMapping("/customer")
    ResponseEntity<List<Customer>> getAllCostumer() {
        //return customerService.findAllCustomer();
        return ResponseEntity.ok(customerService.findAllCustomer());
    }

    @GetMapping("/customer/{id}")
    ResponseEntity<Customer> getCustomer(@PathVariable(name = "id") Integer id) {
        //return customerService.findCustomerById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("token","123")
                .body(customerService.findCustomerById(id));
    }


    // https://www.google.com:8080/customer2?name=monika&phone=123
    @GetMapping("/customer2")
    ResponseEntity<String> getCustomer(@RequestParam String name, @RequestParam(value = "phone",required = false) String customerPhone) {
        //return "Monika";
        return new ResponseEntity<>("Monika",HttpStatus.OK);
    }
    @PostMapping("/customer")
    ResponseEntity<String> addNewCustomer (@RequestBody Customer customer) {
        customerService.addCustomer(customer);
//        return "Inserted Successfully";
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Inserted Successfully");
    }
    @PutMapping("/customer/{id}")
    ResponseEntity<String> updateCustomer(@PathVariable Integer id, @RequestBody Customer customer) {
        customerService.updateCustomer(id,customer);
//        return "Updated Successfully";
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Updated Successfully");
    }
    @DeleteMapping("/customer/{id}")
    ResponseEntity<String> deleteCustomer(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
//        return "Deleted Successfully";
        return ResponseEntity
                .status(HttpStatus.OK)
                .body("Deleted Successfully");
    }

}
/**
 *
 * html
 * jsp
 *
 */
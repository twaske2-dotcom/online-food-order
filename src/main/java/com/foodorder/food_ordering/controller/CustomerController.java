package com.foodorder.food_ordering.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.foodorder.food_ordering.model.Customer;
import com.foodorder.food_ordering.repository.CustomerRepository;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    CustomerRepository customerRepository;

    @PostMapping("/register")
    public String register(@RequestBody Customer customer) {
        Optional<Customer> existing = customerRepository.findByEmail(customer.getEmail());
        if (existing.isPresent()) {
            return "Email already registered!";
        }
        customerRepository.save(customer);
        return "Registration Successful!";
    }

    @PostMapping("/login")
    public String login(@RequestBody Customer customer) {
        Optional<Customer> found = customerRepository.findByEmail(customer.getEmail());
        if (found.isPresent() && found.get().getPassword().equals(customer.getPassword())) {
            String role = found.get().getRole();
            if (role == null) role = "USER";
            return "Login Successful! Welcome " + found.get().getFullName() + "|ROLE:" + role;
        }
        return "Invalid email or password!";
    }
}
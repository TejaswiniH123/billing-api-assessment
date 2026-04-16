package com.example.billingapp.service;

import com.example.billingapp.model.Customer;
import com.example.billingapp.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repo;

    public Customer create(Customer c) {
        if (repo.findByEmail(c.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        return repo.save(c);
    }

    public List<Customer> getAll() {
        return repo.findAll();
    }

    public Customer getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }
}
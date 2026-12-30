package com.codomax.ecommerce.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.codomax.ecommerce.entity.Customer;
import com.codomax.ecommerce.exception.ResourceNotFoundException;
import com.codomax.ecommerce.repository.CustomerRepository;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    public CustomerService(CustomerRepository repository) { this.repository = repository; }
    public List<Customer> getAll() { return repository.findAll(); }
    public Customer getById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
    }
    public Customer create(Customer customer) {
        if (repository.findByEmail(customer.getEmail()).isPresent())
            throw new IllegalArgumentException("Email is already registered");
        customer.setId(null);
        return repository.save(customer);
    }
}

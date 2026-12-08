package com.example.warehouse.service;

import com.example.warehouse.dto.CreateCustomerRequest;
import com.example.warehouse.model.Customer;
import com.example.warehouse.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional
    public Customer createCustomer(CreateCustomerRequest request) {
        return customerRepository.save(new Customer(request.name(), request.email()));
    }
}

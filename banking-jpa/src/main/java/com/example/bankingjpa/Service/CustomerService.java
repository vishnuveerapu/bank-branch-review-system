package com.example.bankingjpa.Service;

import com.example.bankingjpa.Model.Customer;
import com.example.bankingjpa.Repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(String name, int age, String gender, String email, Long income, int creditScore, Long phone, String address) {
        if (customerRepository.findByEmail(email) == null) {
            return customerRepository.save(new Customer(name, age, gender, email, income, creditScore, phone, address));
        }
        return null;
    }

    public List<Customer> lookupAll() {
        return customerRepository.findAll();
    }

    public Customer lookupById(int id) {
        return customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found by ID: " + id));
    }

    public Customer lookupByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    public long total() {
        return customerRepository.count();
    }
}

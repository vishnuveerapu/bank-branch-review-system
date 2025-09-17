package com.example.bankingjpa.web;

import com.example.bankingjpa.Model.Customer;
import com.example.bankingjpa.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(
                customer.getName(),
                customer.getAge(),
                customer.getGender(),
                customer.getEmail(),
                customer.getIncome(),
                customer.getCredit_score(),
                customer.getPhone(),
                customer.getAddress()
        );
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.lookupAll();
    }

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable int id) {
        return customerService.lookupById(id);
    }

    @GetMapping("/email/{email}")
    public Customer getCustomerByEmail(@PathVariable String email) {
        return customerService.lookupByEmail(email);
    }
}

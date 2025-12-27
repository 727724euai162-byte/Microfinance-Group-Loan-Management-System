package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public Customer addCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer getCustomerById(Long id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public Customer updateCustomer(Long id, Customer customer) {
        Customer existing = getCustomerById(id);
        existing.setCustomerName(customer.getCustomerName());
        existing.setEmail(customer.getEmail());
        existing.setPhone(customer.getPhone());
        existing.setAddress(customer.getAddress());
        existing.setCreditScore(customer.getCreditScore());
        return customerRepo.save(existing);
    }

    public Page<Customer> getCustomersPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("customerId").ascending());
        return customerRepo.findAll(pageable);
    }

    public Customer getCustomerByEmail(String email) {
        Optional<Customer> opt = customerRepo.findByEmail(email);
        return opt.orElseThrow(
            () -> new RuntimeException("Customer not found with email: " + email));
    }

    public List<Customer> getCustomersByCreditScore(Double score) {
        return customerRepo.findByCreditScoreGreaterThanEqual(score);
    }
}

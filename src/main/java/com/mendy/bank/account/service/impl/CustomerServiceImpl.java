package com.mendy.bank.account.service.impl;

import com.mendy.bank.account.entity.Customer;
import com.mendy.bank.account.repository.CustomerRepository;
import com.mendy.bank.account.service.CustomerService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Customer getCustomerById(Long id) {
            return customerRepository.findById(id.toString()).orElseThrow(()->new RuntimeException("Customer not found"));
    }
}

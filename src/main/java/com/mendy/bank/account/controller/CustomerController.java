package com.mendy.bank.account.controller;


import com.mendy.bank.account.dto.CustomerDto;
import com.mendy.bank.account.entity.Customer;
import com.mendy.bank.account.mapper.CustomerMapper;
import com.mendy.bank.account.repository.CustomerRepository;
import com.mendy.bank.account.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private CustomerMapper customerMapper;
    @Autowired
    private CustomerRepository customerRepository;

    @PostMapping
    public ResponseEntity<?>createCustomer(@RequestBody CustomerDto customerDto){
        Customer customer = customerMapper.toCustomer(customerDto);

         customer=customerService.saveCustomer(customer);
        return ResponseEntity.ok(customer);
    }
    @GetMapping
    public ResponseEntity<?> getAllCustomers(){
        return ResponseEntity.ok(customerService.getAllCustomers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable Long id){
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }


}

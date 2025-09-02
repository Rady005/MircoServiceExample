package com.mendy.bank.account.mapper;

import com.mendy.bank.account.dto.CustomerDto;
import com.mendy.bank.account.entity.Customer;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class CustomerMapper {

    public Customer toCustomer(CustomerDto customerDto){
        Customer customer = new Customer();
        customer.setName(customerDto.getName());
        customer.setEmail(customerDto.getEmail());
        customer.setMobileNumber(customerDto.getMobileNumber());
        customer.setCreateDate(LocalDate.parse(customerDto.getCreateDate()));
        return customer;
    }

}

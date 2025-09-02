package com.mendy.bank.account.mapper;


import com.mendy.bank.account.dto.AccountDto;
import com.mendy.bank.account.entity.Account;
import com.mendy.bank.account.entity.Customer;
import com.mendy.bank.account.repository.CustomerRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {
    @Autowired
    private CustomerRepository customerRepository;

    public Account toAccount(AccountDto accountDto){

        Account account = new Account();
        account.setAccountType(accountDto.getAccountType());
        account.setBranchAddress(accountDto.getBranchAddress());

        Customer customer = customerRepository.findById(String.valueOf(Long.parseLong(accountDto.getCustomerId())))
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));
        account.setCustomerId(customer);
        account.setCreateDate(accountDto.getCreateDate());
        account.setAccountNumber(accountDto.getAccountNumber());

        return account;
    }
}

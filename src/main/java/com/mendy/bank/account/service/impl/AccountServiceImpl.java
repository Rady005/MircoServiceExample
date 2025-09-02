package com.mendy.bank.account.service.impl;

import com.mendy.bank.account.entity.Account;
import com.mendy.bank.account.repository.AccountRepository;
import com.mendy.bank.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public Account createAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public Account getByAccountNumber(Long accountNumber) {
        return accountRepository.findById(accountNumber).orElseThrow(()->new RuntimeException("Account not found"));
    }

    @Override
    public List<Account> getAllAccount() {
        return accountRepository.findAll();
    }
}

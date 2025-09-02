package com.mendy.bank.account.service;

import com.mendy.bank.account.entity.Account;

import java.util.List;

public interface AccountService {

    Account createAccount(Account account);
    Account getByAccountNumber(Long accountNumber);
    List<Account> getAllAccount();
}

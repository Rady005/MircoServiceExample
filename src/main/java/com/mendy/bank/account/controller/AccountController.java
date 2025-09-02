package com.mendy.bank.account.controller;

import com.mendy.bank.account.dto.AccountDto;
import com.mendy.bank.account.entity.Account;
import com.mendy.bank.account.mapper.AccountMapper;

import com.mendy.bank.account.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private AccountMapper accountMapper;

    @PostMapping
    public ResponseEntity<Account> addAccount(@RequestBody AccountDto accountDto){
        Account account = accountMapper.toAccount(accountDto);
        account = accountService.createAccount(account);
        return ResponseEntity.ok(account);
    }
    @GetMapping
    public ResponseEntity<?> getAllAccounts(){
        return ResponseEntity.ok(accountService.getAllAccount());
    }
    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getAccountByAccountNumber(@PathVariable Long accountNumber) {
        return ResponseEntity.ok(accountService.getByAccountNumber(accountNumber));
    }


}

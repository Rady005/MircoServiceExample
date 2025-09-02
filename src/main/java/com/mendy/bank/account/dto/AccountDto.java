package com.mendy.bank.account.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class AccountDto {

    private Long accountNumber;
    private String customerId;
    private String accountType;
    private String branchAddress;
    private LocalDate createDate;
}

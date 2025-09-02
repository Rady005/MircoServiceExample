package com.mendy.bank.account.dto;

import lombok.Data;

@Data
public class CustomerDto {
    private String customerId;
    private String name;
    private String email;
    private String mobileNumber;
    private String createDate;

}

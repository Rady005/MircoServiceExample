package com.mendy.bank.account.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;



@Data
@Entity
@Table(name = "accounts")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long accountNumber;
    private String customerId;
    private String accountType;
    private String branchAddress;
    private LocalDate createDate;


}

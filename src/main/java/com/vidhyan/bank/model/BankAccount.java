package com.vidhyan.bank.model;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder



public class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;
    private double interestRate;
    private double dailyWithdraw;
    @Builder.Default
    private List<Transaction> transactions = new ArrayList<>();
}

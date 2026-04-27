package com.vidhyan.bank.service;
import com.vidhyan.bank.exception.AccountNotFoundException;
import com.vidhyan.bank.exception.DailyLimitExceededException;
import com.vidhyan.bank.exception.InsufficientBalanceException;
import com.vidhyan.bank.model.BankAccount;
import com.vidhyan.bank.model.Transaction;
 import  java.time.LocalDateTime;
 import java.util.*;


public class BankService {
    private static final double MIN_BALANCE = 1000;
    private static final double DAILY_LIMIT = 25000;

    private final Map<Integer,BankAccount> accounts = new HashMap<>();

    public BankAccount createAccount(BankAccount account){
        accounts.put(account.getAccountNumber(),account);
        return account;
    }
    public BankAccount getAccount(int accountNumber){
        if(!accounts.containsKey(accountNumber)){
            throw new AccountNotFoundException("Account number not found");
        }
        return accounts.get(accountNumber);
    }

    public void deposit(int accountNumber, double amount){
        BankAccount account = getAccount(accountNumber);
        account.setBalance(account.getBalance()+amount);
        account.getTransactions().add(Transaction.builder().type("Deposit").amount(amount).timestamp(LocalDateTime.now()).build());
    }
    public void withdraw(int accountNumber, double amount){
        BankAccount account = getAccount(accountNumber);
        if(account.getDailyWithdraw()+amount >= DAILY_LIMIT){
            throw new DailyLimitExceededException("Daily limit exceeded");
        }
        if(account.getBalance()-amount < MIN_BALANCE){
            throw new InsufficientBalanceException("Minimum balance must be 1000");
        }
        account.setBalance(account.getBalance()-amount);
        account.setDailyWithdraw(account.getDailyWithdraw()+amount);
        account.getTransactions().add(Transaction.builder().type("Withdraw").amount(amount).timestamp(LocalDateTime.now()).build());
    }

    public double calculateMonthlyInterest(int accountNumber){

        BankAccount account = getAccount(accountNumber);

        return account.getBalance()
                * account.getInterestRate()
                /12;
    }

    public List<Transaction> getTransactions(int accountNumber){
        return getAccount(accountNumber).getTransactions();
    }
}
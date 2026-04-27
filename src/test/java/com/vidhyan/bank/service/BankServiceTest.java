package com.vidhyan.bank.service;



import com.vidhyan.bank.exception.DailyLimitExceededException;
import com.vidhyan.bank.exception.InsufficientBalanceException;
import com.vidhyan.bank.model.BankAccount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankServiceTest {

    private BankService bankService;

    @BeforeEach
    void setUp() {

        bankService = new BankService();

        BankAccount account =
                BankAccount.builder()
                        .accountNumber(101)
                        .holderName("Vidhyan")
                        .balance(5000)
                        .interestRate(0.06)
                        .dailyWithdraw(0)
                        .build();

        bankService.createAccount(account);
    }


    @Test
    @DisplayName("Should create account successfully")
    void shouldCreateAccount(){

        BankAccount account =
                bankService.getAccount(101);

        assertEquals(
                "Vidhyan",
                account.getHolderName()
        );
    }



    @Test
    @DisplayName("Should deposit successfully")
    void shouldDepositSuccessfully(){

        bankService.deposit(101,5000);

        assertEquals(
                10000,
                bankService.getAccount(101).getBalance()
        );
    }



    @Test
    @DisplayName("Should withdraw successfully")
    void shouldWithdrawSuccessfully(){

        bankService.withdraw(101,3000);

        assertEquals(
                2000,
                bankService.getAccount(101).getBalance()
        );
    }



    @Test
    @DisplayName("Should throw when balance goes below minimum")
    void shouldThrowInsufficientBalance(){

        assertThrows(
                InsufficientBalanceException.class,
                () -> bankService.withdraw(101,4500)
        );
    }



    @Test
    @DisplayName("Should throw when daily limit exceeded")
    void shouldThrowDailyLimitException(){

        assertThrows(
                DailyLimitExceededException.class,
                () -> bankService.withdraw(101,26000)
        );
    }



    @Test
    @DisplayName("Should record transactions")
    void shouldMaintainTransactionHistory(){

        bankService.deposit(101,1000);

        bankService.withdraw(101,2000);

        assertEquals(
                2,
                bankService.getTransactions(101).size()
        );
    }



    @Test
    @DisplayName("Should calculate monthly interest")
    void shouldCalculateInterest(){

        double interest =
                bankService.calculateMonthlyInterest(101);

        assertEquals(
                25.0,
                interest
        );
    }

}

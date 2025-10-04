package com.bankapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class TestBankService {

    private BankService bankService;
    private User user;
    private BankAccount acc1;
    private BankAccount acc2;

    @BeforeEach
    void createUserAndAccount() {
        bankService = new BankService();
        user = new User("User1", "Инокентий");

        acc1 = bankService.createAccount(user, "1111");
        acc2 = bankService.createAccount(user, "2222");
    }

    @Test
    void testDeposit() {
        bankService.deposit(acc1, new BigDecimal("1500.50"));
        assertEquals(new BigDecimal("1500.50"), acc1.getBalance());
    }

    @Test
    void testWithdraw() {
        bankService.deposit(acc1, new BigDecimal("2333.00"));
        bankService.withdraw(acc1, new BigDecimal("833.00"));
        assertEquals(new BigDecimal("1500.00"), acc1.getBalance());
    }

    @Test
    void testTransfer() {
        bankService.deposit(acc1, new BigDecimal("10000.00"));
        bankService.transfer(acc1, acc2, new BigDecimal("3500.00"));
        assertEquals(new BigDecimal("6500.00"), acc1.getBalance());
        assertEquals(new BigDecimal("3500.00"), acc2.getBalance());
    }

    @Test
    void testGetTotalBalanceForUser() {
        bankService.deposit(acc1, new BigDecimal("5000.00"));
        bankService.deposit(acc2, new BigDecimal("7500.00"));
        BigDecimal total = bankService.getTotalBalance(user);
        assertEquals(new BigDecimal("12500.00"), total);
    }
}

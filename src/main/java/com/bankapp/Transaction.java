package com.bankapp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private final String id;
    private final BigDecimal amount;
    private final TransactionType type;
    private final LocalDateTime date;
    private final BankAccount sourceAccount;
    private final BankAccount targetAccount;

    public Transaction(String id, BigDecimal amount, TransactionType type, BankAccount sourceAccount, BankAccount targetAccount) {
        this.id = id;
        this.amount = amount;
        this.type = type;
        this.date = LocalDateTime.now();
        this.sourceAccount = sourceAccount;
        this.targetAccount = targetAccount;
    }

    public BankAccount getSourceAccount() { return sourceAccount; }

    public BankAccount getTargetAccount() { return targetAccount; }

    @Override
    public String toString() {
        return "Transaction{" +
                "id='" + id + '\'' +
                ", amount=" + amount +
                ", type=" + type +
                ", date=" + date +
                ", source=" + (sourceAccount != null ? sourceAccount.getAccountNumber() : "null") +
                ", target=" + (targetAccount != null ? targetAccount.getAccountNumber() : "null") +
                '}';
    }
}

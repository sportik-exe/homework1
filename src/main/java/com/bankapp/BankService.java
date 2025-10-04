package com.bankapp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankService {

    private final List<Transaction> transactions = new ArrayList<>();

    public BankAccount createAccount(User user, String accountNumber) {
        BankAccount bankAccount = new BankAccount(accountNumber, BigDecimal.ZERO, user);
        user.addAccount(bankAccount);
        return bankAccount;
    }

    public void transfer(BankAccount source, BankAccount target, BigDecimal amount) {
        if (source.getBalance().compareTo(amount) < 0) {
            System.out.println("Недостаточно средств");
            return;
        }

        source.setBalance(source.getBalance().subtract(amount));
        target.setBalance(target.getBalance().add(amount));

        Transaction trn = createTransaction(amount, TransactionType.TRANSFER, source, target);

        source.addTransaction(trn);
        target.addTransaction(trn);
    }

    public void deposit(BankAccount target, BigDecimal amount) {
        target.setBalance(target.getBalance().add(amount));

        Transaction trn = createTransaction(amount, TransactionType.DEPOSIT, null, target);

        target.addTransaction(trn);
    }

    public void withdraw(BankAccount source, BigDecimal amount) {
        if (source.getBalance().compareTo(amount) < 0) {
            System.out.println("Недостаточно средств для снятия");
            return;
        }

        source.setBalance(source.getBalance().subtract(amount));

        Transaction trn = createTransaction(amount, TransactionType.WITHDRAWAL, source, null);

        source.addTransaction(trn);
    }

    private Transaction createTransaction(BigDecimal amount, TransactionType type, BankAccount sourceAccount, BankAccount targetAccount) {
        Transaction txn = new Transaction(
                "TRN" + (transactions.size() + 1), amount, type, sourceAccount, targetAccount);
        transactions.add(txn);
        return txn;
    }

    public List<Transaction> getTransactionHistory(BankAccount account) {
        List<Transaction> history = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getSourceAccount() == account || t.getTargetAccount() == account) {
                history.add(t);
            }
        }
        return history;
    }

    public BigDecimal getTotalBalance(User user) {
        BigDecimal totalBalance = BigDecimal.ZERO;
        for (BankAccount x : user.getAccounts()) {
            totalBalance = totalBalance.add(x.getBalance());
        }
        return totalBalance;
    }
}

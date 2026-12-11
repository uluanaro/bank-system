package ru.uluana.bank.service;

import ru.uluana.bank.model.BankAccount;
import ru.uluana.bank.model.Transaction;
import ru.uluana.bank.model.User;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class BankService {
    private final List<BankAccount> registeredAccounts =
            new ArrayList<>();

    public BankAccount createAccount(User user, String accountNumber) {
        if (accountNumber == null) {
            throw new NullPointerException("Account number is null");
        }
        if (user == null) {
            throw new NullPointerException("User is null");
        }
        for (BankAccount account : registeredAccounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                throw new IllegalStateException(
                        "Account already exists"
                );
            }
        }
        BankAccount bankAccount = new BankAccount(accountNumber, user);
        user.addAccount(bankAccount);
        registeredAccounts.add(bankAccount);
        return bankAccount;
    }
    public List<Transaction> getTransactionHistory(BankAccount account) {
        return account.getTransactions();
    }
    public BigDecimal getTotalBalance(User user) {
        BigDecimal sum = BigDecimal.ZERO;
        for (BankAccount account : user.getAccounts()) {
            sum = sum.add(account.getBalance());
        }
        return sum;
    }
    public void transfer(
            BankAccount source,
            BankAccount target,
            BigDecimal amount) {
        if (source == null || target == null) {
            throw new NullPointerException("Source or target is null");
        }
        if (amount == null) {
            throw new NullPointerException("Amount is null");
        }
        source.transferTo(target, amount);
    }
}

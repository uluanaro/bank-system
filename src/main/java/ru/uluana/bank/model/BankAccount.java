package ru.uluana.bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import ru.uluana.bank.exception.InsufficientFundsException;

public class BankAccount {
    private final String accountNumber;
    private BigDecimal balance;
    private final User owner;
    private final List<Transaction> transactions = new ArrayList<>();

    public BankAccount(String accountNumber, User owner) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = BigDecimal.ZERO;
    }
    private void validateAmount(BigDecimal amount){
        if (amount == null){
            throw new IllegalArgumentException("Amount is null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Amount is negative");
        }

    }
    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        this.balance = this.balance.add(amount);
        addTransaction(new Transaction(amount, "DEPOSIT", LocalDateTime.now(), null, this));
    }
    public void withdraw(BigDecimal amount) throws InsufficientFundsException {
        validateAmount(amount);
        if (balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException(
                    "Insufficient funds"
            );
        }
        this.balance = this.balance.subtract(amount);
        addTransaction(new Transaction(amount, "WITHDRAWAL", LocalDateTime.now(), this, null));
    }
    public void addTransaction(Transaction transaction) {
        if (transaction == null) {
            throw new IllegalArgumentException(
                    "Transaction cannot be null"
            );
        }
        validateAmount(transaction.getAmount());
        this.transactions.add(transaction);
    }
    public void transferTo(BankAccount target, BigDecimal amount) {
        validateAmount(amount);
        if (target == null) {
            throw new IllegalArgumentException("Target account cannot be null");
        }
        if (target == this) {
            throw new IllegalArgumentException("Target account cannot be the same");
        }
        if (this.balance.compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds"
            );
        }
        Transaction newTransaction = new Transaction(amount, "TRANSFER", LocalDateTime.now(), this, target);
        this.balance = this.balance.subtract(amount);
        target.balance = target.balance.add(amount);

        this.addTransaction(newTransaction);
        target.addTransaction(newTransaction);
    }

    public void getTransaction(Transaction transaction) {
        validateAmount(transaction.getAmount());
    }
    public List<Transaction> getTransactions() {
        return List.copyOf(this.transactions);
    }
    public BigDecimal getBalance() {
        return balance;
    }
    public User getOwner() {
        return owner;
    }
    public String getAccountNumber() {
        return accountNumber;
    }
}

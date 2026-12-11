package ru.uluana.bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
public class Transaction {
    private final String id = UUID.randomUUID().toString();
    private final BigDecimal amount;
    private final String type;
    private final LocalDateTime date;
    private final BankAccount sourceAccount;
    private final BankAccount targetAccount;
    public Transaction(BigDecimal amount, String type, LocalDateTime date, BankAccount sourceAccount, BankAccount targetAccount) {
        this.amount = amount;
        this.type = type;
        this.date = date;
        this.sourceAccount = sourceAccount;
        this.targetAccount = targetAccount;
    }
    public String getId() {
        return id;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public String getType() {
        return type;
    }
    public LocalDateTime getDate() {
        return date;
    }
    public BankAccount getSourceAccount() {
        return sourceAccount;
    }
    public BankAccount getTargetAccount() {
        return targetAccount;
    }
    @Override
    public String toString() {
        return "Transaction{" +
                "type='" + type + '\'' +
                ", amount=" + amount +
                ", date=" + date +
                '}';
    }
}

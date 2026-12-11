package ru.uluana.bank.model;

import java.util.ArrayList;
import java.util.List;

public class User {
    final private String id;
    final private String name;
    final private List<BankAccount> accounts = new ArrayList<>();
    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public void addAccount(BankAccount account) {
        if (account == null) {
            throw new NullPointerException();
        }
        accounts.add(account);
    }
    public List<BankAccount> getAccounts() {
        return List.copyOf(accounts);
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}

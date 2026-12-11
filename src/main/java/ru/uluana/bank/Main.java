package ru.uluana.bank;

import ru.uluana.bank.model.BankAccount;
import ru.uluana.bank.model.Transaction;
import ru.uluana.bank.model.User;
import ru.uluana.bank.service.BankService;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        User user = new User("001", "Uluana");
        BankService bankService = new BankService();
        BankAccount first = bankService.createAccount(user, "ACC123");
        BankAccount second = bankService.createAccount(user, "ACC456");
        first.deposit(BigDecimal.valueOf(1000));
        bankService.transfer(first, second, BigDecimal.valueOf(500));
        System.out.println(first.getBalance());
        System.out.println(second.getBalance());
        System.out.println(
                "Total balance: " + bankService.getTotalBalance(user)
        );
        for(Transaction t: first.getTransactions()) {
            System.out.println(t);
        }

    }
}

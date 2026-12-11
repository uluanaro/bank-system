package ru.uluana.bank;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import ru.uluana.bank.model.BankAccount;
import ru.uluana.bank.model.Transaction;
import ru.uluana.bank.model.User;
import ru.uluana.bank.exception.InsufficientFundsException;

import java.math.BigDecimal;
import java.util.List;

public class BankAccountTest {

    private BankAccount account;

    @Before
    public void setUp() {
        User user = new User("1", "Uluana");
        account = new BankAccount("ACC001", user);
    }
    @Test
    public void testInitialBalance() {
        assertEquals(BigDecimal.ZERO, account.getBalance());
    }
    @Test
    public void testDeposit() {
        account.deposit(BigDecimal.valueOf(1000));
        assertEquals(BigDecimal.valueOf(1000), account.getBalance());
    }
    @Test
    public void testWithdraw() {
        account.deposit(BigDecimal.valueOf(1000));
        account.withdraw(BigDecimal.valueOf(500));
        assertEquals(BigDecimal.valueOf(500), account.getBalance());
    }
    @Test
    public void testWithdrawAll() {
        account.deposit(BigDecimal.valueOf(1000));
        account.withdraw(BigDecimal.valueOf(1000));
        assertEquals(BigDecimal.valueOf(0), account.getBalance());
    }
    @Test
    public void testNegativeDeposit() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(BigDecimal.valueOf(-500)));
        assertEquals(BigDecimal.ZERO, account.getBalance());
    }
    @Test
    public void testZeroDeposit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> account.deposit(BigDecimal.ZERO)
        );
        assertEquals(0, account.getBalance().compareTo(BigDecimal.ZERO));
    }
    @Test
    public void testInsufficientFunds() {
        account.deposit(BigDecimal.valueOf(500));
        assertThrows(
                InsufficientFundsException.class,
                () -> account.withdraw(BigDecimal.valueOf(1000))
        );

        assertEquals(
                BigDecimal.valueOf(500),
                account.getBalance()
        );
    }
    @Test
    public void testTransactionHistory() {
        account.deposit(BigDecimal.valueOf(500));
        account.withdraw(BigDecimal.valueOf(200));
        List<Transaction> history = account.getTransactions();
        assertEquals(2, history.size());
        Transaction first = history.get(0);
        assertEquals("DEPOSIT", first.getType());
        assertEquals(BigDecimal.valueOf(500), first.getAmount());
        Transaction second = history.get(1);
        assertEquals("WITHDRAWAL", second.getType());
        assertEquals(BigDecimal.valueOf(200), second.getAmount());

        assertNull(first.getSourceAccount());
        assertSame(account, first.getTargetAccount());

        assertSame(account, second.getSourceAccount());
        assertNull(second.getTargetAccount());
    }
}

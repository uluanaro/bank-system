package ru.uluana.bank;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import ru.uluana.bank.model.BankAccount;
import ru.uluana.bank.model.Transaction;
import ru.uluana.bank.model.User;
import ru.uluana.bank.service.BankService;
import ru.uluana.bank.exception.InsufficientFundsException;

import java.math.BigDecimal;
import java.util.List;

public class BankServiceTest {

    private BankService bankService;
    private User user;
    private BankAccount source;
    private BankAccount target;

    @Before
    public void setUp() {
        bankService = new BankService();
        user = new User("1", "Uluana");

        source = bankService.createAccount(user, "ACC001");
        target = bankService.createAccount(user, "ACC002");
    }
    @Test
    public void testCreateAccount() {
        assertSame(user, source.getOwner());
        assertEquals(2, user.getAccounts().size());
        assertTrue(user.getAccounts().contains(source));
        assertTrue(user.getAccounts().contains(target));
    }
    @Test
    public void testDuplicateAccount() {
        assertThrows(IllegalStateException.class, () -> bankService.createAccount(user, "ACC001"));
    }
    @Test
    public void testTransfer() {
        source.deposit(BigDecimal.valueOf(1000));

        bankService.transfer(
                source, target, BigDecimal.valueOf(300)
        );

        assertEquals(BigDecimal.valueOf(700), source.getBalance());
        assertEquals(BigDecimal.valueOf(300), target.getBalance());
    }
    @Test
    public void testTransferInsufficientFunds() {
        source.deposit(BigDecimal.valueOf(500));
        assertThrows(
                InsufficientFundsException.class,
                () -> bankService.transfer(
                        source, target, BigDecimal.valueOf(1000)
                )
        );

        assertEquals(BigDecimal.valueOf(500), source.getBalance());
        assertEquals(BigDecimal.ZERO, target.getBalance());

        assertEquals(1, source.getTransactions().size());
        assertEquals(0, target.getTransactions().size());
    }
    @Test
    public void testTransferToSameAccount() {
        source.deposit(BigDecimal.valueOf(1000));
        assertThrows(IllegalArgumentException.class, () -> source.transferTo(source, BigDecimal.valueOf(500)));
        assertEquals(BigDecimal.valueOf(1000), source.getBalance());
    }
    @Test
    public void testTotalBalance() {
        source.deposit(BigDecimal.valueOf(1000));
        target.deposit(BigDecimal.valueOf(500));
        assertEquals(
                BigDecimal.valueOf(1500),
                bankService.getTotalBalance(user)
        );
    }
    @Test
    public void testTransferHistory() {

        source.deposit(BigDecimal.valueOf(1000));
        bankService.transfer(
                source, target, BigDecimal.valueOf(500)
        );
        List<Transaction> historySource = source.getTransactions();
        List<Transaction> historyTarget = target.getTransactions();
        assertSame(historySource.get(1), historyTarget.get(0));
        assertEquals(2, historySource.size());
        assertEquals(1, historyTarget.size());

        Transaction transfer = historySource.get(1);

        assertEquals("TRANSFER", transfer.getType());
        assertEquals(BigDecimal.valueOf(500), transfer.getAmount());
        assertSame(source, transfer.getSourceAccount());
        assertSame(target, transfer.getTargetAccount());
    }
}

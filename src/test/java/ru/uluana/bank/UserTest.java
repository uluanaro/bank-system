package ru.uluana.bank;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import ru.uluana.bank.model.User;
import ru.uluana.bank.model.BankAccount;

public class UserTest {

    private User user;
    private BankAccount account;

    @Before
    public void setUp() {
        user = new User("1", "Uluana");
        account = new BankAccount("ACC001", user);
    }
    @Test
    public void testInitialAccounts() {
        assertEquals(user.getAccounts().size(), 0);
    }
    @Test
    public void testAddAccount() {
        user.addAccount(account);
        assertEquals(user.getAccounts().size(), 1);
        assertSame(account, user.getAccounts().get(0));
    }
    @Test
    public void testNullAccount() {
        assertThrows(NullPointerException.class, () -> user.addAccount(null));
    }
    @Test
    public void testImmutableAccounts() {
        user.addAccount(account);
        assertThrows(UnsupportedOperationException.class, () -> user.getAccounts().clear());
        assertEquals(user.getAccounts().size(), 1);
    }
}

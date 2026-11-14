package ie.tus.gitdemo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    void testInitialBalance() {
        BankAccount account = new BankAccount();

        assertEquals(0, account.getBalance());
    }
    @Test
    void testDepositIncreasesBalance() {
        BankAccount account = new BankAccount();

        account.deposit(100);

        assertEquals(100, account.getBalance());
    }
    @Test
    void testNegativeDepositIsRejected() {
        BankAccount account = new BankAccount();

        assertThrows(IllegalArgumentException.class,
            () -> account.deposit(-50));
    }

    @Test
    void testZeroDepositIsRejected() {
        BankAccount account = new BankAccount();

        assertThrows(IllegalArgumentException.class,
            () -> account.deposit(0));
    }
    @Test
    void testWithdrawReducesBalance() {
        BankAccount account = new BankAccount();

        account.deposit(200);
        account.withdraw(75);

        assertEquals(125, account.getBalance());
    }
    @Test
    void testWithdrawMoreThanBalance() {
        BankAccount account = new BankAccount();

        account.deposit(100);

        assertThrows(IllegalArgumentException.class,
            () -> account.withdraw(150));

        assertEquals(100, account.getBalance());
    }
    @Test
    void testWithdrawZero() {
        BankAccount account = new BankAccount();

        account.deposit(100);

        assertThrows(IllegalArgumentException.class,
            () -> account.withdraw(0));
    }

    @Test
    void testWithdrawNegativeAmount() {
        BankAccount account = new BankAccount();

        account.deposit(100);

        assertThrows(IllegalArgumentException.class,
            () -> account.withdraw(-50));
    }
    @Test
    void testWithdrawExactBalance() {
        BankAccount account = new BankAccount();

        account.deposit(100);
        account.withdraw(100);

        assertEquals(0, account.getBalance());
    }
}
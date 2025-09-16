package org.example;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {
    private BankAccount account;

    @BeforeEach
    void setUp() {
        account = new BankAccount();
    }

    @Test
    void testDepositPositive() {
        account.deposit(100.0);
        assertEquals(100.0, account.getBalance());
    }

    @Test
    void testDepositZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
    }

    @Test
    void testDepositNegativeThrows() {
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50));
    }

    @Test
    void testWithdrawWithinBalance() {
        account.deposit(100.0);
        account.withdraw(40.0);
        assertEquals(60.0, account.getBalance());
    }

    @Test
    void testWithdrawMoreThanBalanceThrows() {
        account.deposit(50.0);
        assertThrows(IllegalStateException.class, () -> account.withdraw(100.0));
    }
}
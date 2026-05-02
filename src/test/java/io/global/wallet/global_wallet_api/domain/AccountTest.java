package io.global.wallet.global_wallet_api.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class AccountTest {

    @Test
    @DisplayName("Should deposit money correctly")
    void shouldDepositMoney() {
        var account = new  Account(UUID.randomUUID(), "John Doe", Money.of(100, "USD"));
        account.deposit(Money.of(50, "USD"));

        assertEquals(new BigDecimal("150.00"), account.getBalance().amount());
    }

    @Test
    @DisplayName("Should throw exception when depositing different currency")
    void shouldNotDepositDifferentCurrency() {
        var account = new Account(UUID.randomUUID(), "John Doe", Money.of(100, "USD"));
        var euroMoney = Money.of(50, "EUR");

        assertThrows(IllegalArgumentException.class, () -> account.deposit(euroMoney));
    }
}
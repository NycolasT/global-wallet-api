package io.global.wallet.global_wallet_api.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    @DisplayName("Should create Money with correct scale and currency")
    void shouldCreateMoneyCorrectly() {
        var money = Money.of(100.5, "USD");

        assertEquals(new BigDecimal("100.50"), money.amount());
        assertEquals("USD", money.currency().getCurrencyCode());
    }

    @Test
    @DisplayName("Should throw exception when amount is null")
    void shouldThrowExceptionWhenNull() {
        assertThrows(IllegalArgumentException.class, () -> new Money(null, null));
    }
}
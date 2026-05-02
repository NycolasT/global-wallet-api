package io.global.wallet.global_wallet_api.domain;

import java.math.BigDecimal;
import java.util.Currency;

public interface CurrencyConverter {
    Money convert(Money amount, Currency targetCurrency);
}
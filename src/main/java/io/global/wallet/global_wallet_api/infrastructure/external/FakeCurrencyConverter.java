package io.global.wallet.global_wallet_api.infrastructure.external;

import io.global.wallet.global_wallet_api.domain.CurrencyConverter;
import io.global.wallet.global_wallet_api.domain.Money;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.Currency;

@Component
public class FakeCurrencyConverter implements CurrencyConverter {
    @Override
    public Money convert(Money amount, Currency targetCurrency) {
        BigDecimal fakeRate = new BigDecimal("1.1");
        return new Money(amount.amount().multiply(fakeRate), targetCurrency);
    }
}
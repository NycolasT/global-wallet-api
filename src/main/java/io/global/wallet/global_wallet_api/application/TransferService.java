package io.global.wallet.global_wallet_api.application;

import io.global.wallet.global_wallet_api.domain.AccountRepository;
import io.global.wallet.global_wallet_api.domain.CurrencyConverter;
import io.global.wallet.global_wallet_api.domain.Money;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class TransferService {

    private final AccountRepository accountRepository;
    private final CurrencyConverter currencyConverter; // Nova dependência

    public TransferService(AccountRepository accountRepository, CurrencyConverter currencyConverter) {
        this.accountRepository = accountRepository;
        this.currencyConverter = currencyConverter;
    }

    @Transactional
    public void transfer(UUID fromId, UUID toId, Money amount) {
        var fromAccount = accountRepository.findById(fromId)
                .orElseThrow(() -> new IllegalArgumentException("Source account not found"));
        var toAccount = accountRepository.findById(toId)
                .orElseThrow(() -> new IllegalArgumentException("Destination account not found"));

        // Retira da conta de origem (mesma moeda)
        fromAccount.withdraw(amount);

        // Se a moeda de destino for diferente, converte o valor
        Money amountToDeposit = toAccount.getBalance().currency().equals(amount.currency())
                ? amount
                : currencyConverter.convert(amount, toAccount.getBalance().currency());

        toAccount.deposit(amountToDeposit);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }
}
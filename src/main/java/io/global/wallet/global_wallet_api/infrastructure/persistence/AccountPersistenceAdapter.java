package io.global.wallet.global_wallet_api.infrastructure.persistence;

import io.global.wallet.global_wallet_api.infrastructure.persistence.entities.AccountEntity;

import io.global.wallet.global_wallet_api.domain.Account;
import io.global.wallet.global_wallet_api.domain.AccountRepository;
import io.global.wallet.global_wallet_api.domain.Money;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component // Isso diz ao Spring: "Eu sou o Bean que você estava procurando!"
public class AccountPersistenceAdapter implements AccountRepository {

    private final SpringDataAccountRepository springDataRepository;

    public AccountPersistenceAdapter(SpringDataAccountRepository springDataRepository) {
        this.springDataRepository = springDataRepository;
    }

    @Override
    public Optional<Account> findById(UUID id) {
        return springDataRepository.findById(id)
                .map(entity -> new Account(
                        entity.getId(),
                        entity.getOwnerName(),
                        Money.of(entity.getBalanceAmount().doubleValue(), entity.getCurrencyCode())
                ));
    }

    @Override
    public void save(Account account) {
        AccountEntity entity = new AccountEntity(
                account.getId(),
                account.getOwnerName(),
                account.getBalance().amount(),
                account.getBalance().currency().getCurrencyCode()
        );
        springDataRepository.save(entity);
    }
}
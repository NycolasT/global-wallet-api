package io.global.wallet.global_wallet_api.domain;

import java.util.Optional;
import java.util.UUID;

/**
 * Esta é uma "Porta" de saída.
 * O domínio diz o que precisa, a infraestrutura (JPA) dirá como fazer.
 */
public interface AccountRepository {
    Optional<Account> findById(UUID id);
    void save(Account account);
}
package io.global.wallet.global_wallet_api.infrastructure.persistence;

import io.global.wallet.global_wallet_api.infrastructure.persistence.entities.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, UUID> {
}
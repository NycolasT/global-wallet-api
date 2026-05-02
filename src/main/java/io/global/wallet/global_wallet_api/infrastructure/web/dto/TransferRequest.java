package io.global.wallet.global_wallet_api.infrastructure.web.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferRequest(
        UUID fromAccountId,
        UUID toAccountId,
        BigDecimal amount,
        String currency,
        String ownerName
) {}
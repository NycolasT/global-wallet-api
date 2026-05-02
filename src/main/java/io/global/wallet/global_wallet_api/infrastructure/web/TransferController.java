package io.global.wallet.global_wallet_api.infrastructure.web;

import io.global.wallet.global_wallet_api.application.TransferService;
import io.global.wallet.global_wallet_api.domain.Account;
import io.global.wallet.global_wallet_api.domain.AccountRepository;
import io.global.wallet.global_wallet_api.domain.Money;
import io.global.wallet.global_wallet_api.infrastructure.web.dto.TransferRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/transfers")
public class TransferController {

    private final TransferService transferService;
    private final AccountRepository accountRepository; // Injetado para permitir a criação de contas

    public TransferController(TransferService transferService, AccountRepository accountRepository) {
        this.transferService = transferService;
        this.accountRepository = accountRepository;
    }

    @PostMapping
    public ResponseEntity<String> executeTransfer(@RequestBody TransferRequest request) {
        transferService.transfer(
                request.fromAccountId(),
                request.toAccountId(),
                Money.of(request.amount().doubleValue(), request.currency())
        );
        return ResponseEntity.ok("Transfer executed successfully!");
    }

    @PostMapping("/accounts")
    public ResponseEntity<String> createAccount(@RequestBody TransferRequest request) {
        // Criamos o objeto de domínio
        var newAccount = new Account(
                UUID.randomUUID(),
                request.ownerName(),
                Money.of(request.amount().doubleValue(), request.currency())
        );

        // Salvamos no banco através do nosso Adapter
        accountRepository.save(newAccount);

        return ResponseEntity.status(201).body("Account created with ID: " + newAccount.getId());
    }
}
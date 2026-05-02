package io.global.wallet.global_wallet_api.domain;

import java.util.UUID;

public class Account {
    private final UUID id;
    private final String ownerName;
    private Money balance;

    public Account(UUID id, String ownerName, Money initialBalance) {
        this.id = id;
        this.ownerName = ownerName;
        this.balance = initialBalance;
    }

    public void deposit(Money amount) {
        validateCurrency(amount);
        this.balance = new Money(this.balance.amount().add(amount.amount()), this.balance.currency());
    }

    public void withdraw(Money amount) {
        validateCurrency(amount);
        if (this.balance.amount().compareTo(amount.amount()) < 0) {
            throw new IllegalArgumentException("Insufficient funds for withdrawal");
        }
        this.balance = new Money(this.balance.amount().subtract(amount.amount()), this.balance.currency());
    }

    private void validateCurrency(Money amount) {
        if (!amount.currency().equals(this.balance.currency())) {
            throw new IllegalArgumentException("Currency mismatch");
        }
    }

    public UUID getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public Money getBalance() { return balance; }
}
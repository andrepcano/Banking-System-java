package com.bank.model;

import com.bank.exception.InsufficientFundsException;

import java.util.UUID;

public class CheckingAccount extends Account {
    private Double overdraftLimit;

    public CheckingAccount(UUID id, String owner, Double balance, Double overdraftLimit) {
        super(id, owner, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public Double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (balance - amount < -overdraftLimit) {
            throw new InsufficientFundsException(
                    "Saldo insuficiente. Saldo atual: " + balance +
                            ", limite especial: " + overdraftLimit +
                            ", valor tentado: " + amount
            );
        }

        balance -= amount;
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    public double monthlyFee() {
        return 25.0;
    }
}


package com.bank.model;

import java.util.UUID;

public class SavingsAccount extends Account{
    private Double interestRate;

    public SavingsAccount(UUID id, String owner, Double balance, Double interestRate) {
        super(id, owner, balance);
        this.interestRate = interestRate;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    public double monthlyFee() {
        return -(balance * interestRate);
    }

}

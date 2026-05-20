package com.bank.model;

import com.bank.exception.InsufficientFundsException;

import java.util.UUID;

public abstract class Account implements Comparable<Account>{
    protected UUID id;
    protected String owner;
    protected Double balance;

    public Account(UUID id, String owner, Double balance) {
        this.id = id;
        this.owner = owner;
        this.balance = balance;
    }

    public UUID getId() {
        return id;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Double getBalance() {
        return balance;
    }

    @Override
    public int compareTo(Account other) {
        return balance.compareTo(other.getBalance());
    }

    public void deposit(double amount){
        balance += amount;
    }

    public void withdraw(double amount) {

        if (amount <= 0 || amount > balance) {
            throw new InsufficientFundsException("Withdraw is impossible because the balance is insufficient");
        }

        balance -= amount;
    }

    public abstract String getAccountType();

    public abstract double monthlyFee();

}

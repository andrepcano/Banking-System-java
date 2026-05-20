package com.bank.service;

import com.bank.model.Account;
import com.bank.record.Transaction;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BankService {

    private Bank<? extends Account> bank;

    public BankService(Bank<? extends Account> bank) {
        this.bank = bank;
    }

    public List<? extends Account> topAccounts(int n) {
        return bank.getAccounts().stream().sorted(Comparator.comparingDouble(Account::getBalance)
                .reversed()).limit(n).collect(Collectors.toList());

    }

    public double totalDeposited() {
        return bank.getAccounts().stream()
                .flatMap(account -> bank.getStatement(account.getId().toString()).stream())
                .filter(t -> t.type() == Transaction.Type.DEPOSIT)
                .mapToDouble(Transaction::amount)
                .sum();
    }

    public String richestClient() {
        return bank.getAccounts().stream()
                .max(Comparator.comparingDouble(Account::getBalance))
                .map(Account::getOwner)
                .orElse("Nothing account founded");
    }

    public static <T extends Account> T findCheapest(List<T> accounts) {
        return accounts.stream()
                .min(Comparator.comparingDouble(Account::monthlyFee))
                .orElseThrow(() -> new RuntimeException("Empty list"));
    }
}

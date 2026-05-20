package com.bank;

import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientFundsException;
import com.bank.model.Account;
import com.bank.model.CheckingAccount;
import com.bank.model.SavingsAccount;
import com.bank.service.Bank;
import com.bank.service.BankService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {

        // --- Creating accounts ---
        CheckingAccount john  = new CheckingAccount(UUID.randomUUID(), "John",  1000.0, 500.0);
        CheckingAccount mary  = new CheckingAccount(UUID.randomUUID(), "Mary",  2500.0, 1000.0);
        SavingsAccount  anna  = new SavingsAccount(UUID.randomUUID(),  "Anna",  5000.0, 0.01);
        SavingsAccount  peter = new SavingsAccount(UUID.randomUUID(),  "Peter", 800.0,  0.005);

        // --- Populating the bank ---
        Bank<Account> bank = new Bank<>();
        bank.addAccount(john);
        bank.addAccount(mary);
        bank.addAccount(anna);
        bank.addAccount(peter);

        // --- Normal operations ---
        bank.deposit(john.getId().toString(),  500.0);
        bank.deposit(mary.getId().toString(),  1000.0);
        bank.withdraw(anna.getId().toString(), 200.0);
        bank.transfer(mary.getId().toString(), peter.getId().toString(), 300.0);

        // --- Testing InsufficientFundsException ---
        try {
            bank.withdraw(peter.getId().toString(), 99999.0);
        } catch (InsufficientFundsException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        // --- Testing AccountNotFoundException ---
        try {
            bank.deposit("non-existent-id", 100.0);
        } catch (AccountNotFoundException e) {
            System.out.println("Expected error: " + e.getMessage());
        }

        // --- Balances before monthly fees ---
        System.out.println("\n--- Balances before monthly fees ---");
        bank.getAccounts().forEach(account ->
                System.out.println(account.getAccountType() + " | " + account.getOwner() + " | $ " + account.getBalance())
        );

        // --- Applying monthly fees ---
        bank.applyMonthlyFees();

        // --- Balances after monthly fees ---
        System.out.println("\n--- Balances after monthly fees ---");
        bank.getAccounts().forEach(account ->
                System.out.println(account.getAccountType() + " | " + account.getOwner() + " | $ " + account.getBalance())
        );

        // --- BankService reports ---
        BankService service = new BankService(bank);

        System.out.println("\n--- Top 2 accounts by balance ---");
        service.topAccounts(2).forEach(account ->
                System.out.println(account.getOwner() + " | $ " + account.getBalance())
        );

        System.out.println("\n--- Total deposited ---");
        System.out.println("$ " + service.totalDeposited());

        System.out.println("\n--- Richest client ---");
        System.out.println(service.richestClient());

        System.out.println("\n--- Account with lowest fee ---");
        List<Account> allAccounts = new ArrayList<>(bank.getAccounts());
        Account cheapest = BankService.findCheapest(allAccounts);
        System.out.printf(cheapest.getOwner() + " | fee: " + "%.3f",cheapest.monthlyFee());
    }
}
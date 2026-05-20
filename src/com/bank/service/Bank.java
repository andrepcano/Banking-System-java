package com.bank.service;

import com.bank.exception.AccountNotFoundException;
import com.bank.model.Account;
import com.bank.record.Transaction;

import java.time.LocalDateTime;
import java.util.*;

public class Bank <T extends Account> {

    private Map<String, T> accounts = new HashMap<>();
    private Map<String, List<Transaction>> history = new HashMap<>();

    public void addAccount(T account) {
        String id = account.getId().toString();
        accounts.put(id, account);
        history.put(id, new ArrayList<>());
    }

    public void deposit(String id, double amount) {
        T account = accounts.get(id);
        if (account == null) {
            throw new AccountNotFoundException("Account not founded: " + id);
        }
        account.deposit(amount);
        history.get(id).add(new Transaction(Transaction.Type.DEPOSIT, amount, LocalDateTime.now(), "Deposit"));
    }

    public void withdraw(String id, double amount) {
        T account = accounts.get(id);
        if (account == null) {
            throw new AccountNotFoundException("Account not founded: " + id);
        }
        account.withdraw(amount);
        history.get(id).add(new Transaction(Transaction.Type.WITHDRAW, amount, LocalDateTime.now(), "Withdraw"));
    }

    public void transfer(String fromId, String toId, double amount) {
        T from = accounts.get(fromId);
        T to = accounts.get(toId);
        if (from == null) {
            throw new AccountNotFoundException("Account not founded: " + fromId);
        }
        if (to == null) {
            throw new AccountNotFoundException("Account not founded: " + toId);
        }

        from.withdraw(amount);
        to.deposit(amount);
        history.get(fromId).add(new Transaction(Transaction.Type.TRANSFER, amount, LocalDateTime.now(), "Transfer"));
        history.get(toId).add(new Transaction(Transaction.Type.TRANSFER, amount, LocalDateTime.now(), "Transfer"));
    }

    public List<Transaction> getStatement(String id) {
        T account = accounts.get(id);
        if (!history.containsKey(id)) {
            throw new AccountNotFoundException("Account not founded: " + id);
        }

        //unmodifiableList devolve uma lista que o código de fora consegue ler mas não consegue adicionar ou remover itens. Protege o histórico.
        return Collections.unmodifiableList(history.get(id));
    }

    public void applyMonthlyFees() {
        accounts.values().forEach(accounts -> {
            accounts.deposit(-accounts.monthlyFee());
        });
    }


    //Mesma ideia do unmodifiableList, deixa ler, não deixa modificar de fora.
    public Collection<T> getAccounts() {
        return Collections.unmodifiableCollection(accounts.values());
    }
}

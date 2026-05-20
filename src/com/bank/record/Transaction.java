package com.bank.record;

import java.time.LocalDateTime;

public record Transaction(Type type, double amount, LocalDateTime timestamp, String description) {

    public enum Type {
        DEPOSIT,
        WITHDRAW,
        TRANSFER;
    }
}

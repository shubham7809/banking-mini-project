package com.bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final TransactionType type;
    private final double amount;
    private final double balanceAfter;
    private final LocalDateTime time = LocalDateTime.now();

    public Transaction(TransactionType type, double amount, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    @Override
    public String toString() {
        return time.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"))
                + " | " + type + " | " + amount + " | Balance: " + balanceAfter;
    }
}
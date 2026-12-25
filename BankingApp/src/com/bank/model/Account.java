package com.bank.model;

import java.util.ArrayList;
import java.util.List;
import com.bank.exception.InsufficientBalanceException;

public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(String accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
        record(TransactionType.DEPOSIT, amount);
    }

    
    public abstract void withdraw(double amount) throws InsufficientBalanceException;

    public abstract String getAccountType();

  
    protected void debit(double amount, TransactionType type) {
        balance -= amount;
        record(type, amount);
    }

    protected void credit(double amount, TransactionType type) {
        balance += amount;
        record(type, amount);
    }

    private void record(TransactionType type, double amount) {
        transactions.add(new Transaction(type, amount, balance));
    }

    public String getAccountNumber() { return accountNumber; }
    public String getHolderName()    { return holderName; }
    public double getBalance()       { return balance; }
    public List<Transaction> getTransactions() { return transactions; }

    @Override
    public String toString() {
        return getAccountType() + " | " + accountNumber + " | " + holderName + " | Balance: " + balance;
    }
}
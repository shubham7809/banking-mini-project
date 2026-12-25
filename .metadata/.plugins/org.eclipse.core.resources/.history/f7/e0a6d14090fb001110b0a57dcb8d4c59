package com.bank.model;

import com.bank.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {
    private static final double MIN_BALANCE = 500;
    private static final double INTEREST_RATE = 0.04; // 4% per year

    public SavingsAccount(String accNo, String name, double openingBalance) {
        super(accNo, name, openingBalance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (getBalance() - amount < MIN_BALANCE)
            throw new InsufficientBalanceException("Savings account must keep minimum balance of " + MIN_BALANCE);
        debit(amount, TransactionType.WITHDRAW);
    }

    public void addInterest() {
        credit(getBalance() * INTEREST_RATE, TransactionType.INTEREST);
    }

    @Override
    public String getAccountType() { return "SAVINGS"; }
}
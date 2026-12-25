package com.bank.model;

import com.bank.exception.InsufficientBalanceException;

public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = 5000;

    public CurrentAccount(String accNo, String name, double openingBalance) {
        super(accNo, name, openingBalance);
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive");
        if (getBalance() - amount < -OVERDRAFT_LIMIT)
            throw new InsufficientBalanceException("Overdraft limit of " + OVERDRAFT_LIMIT + " exceeded");
        debit(amount, TransactionType.WITHDRAW);
    }

    @Override
    public String getAccountType() { return "CURRENT"; }
}
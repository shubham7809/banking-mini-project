package com.bank.service;

import java.util.HashMap;
import java.util.Map;
import com.bank.exception.InsufficientBalanceException;
import com.bank.model.*;

public class BankService {
    private final Map<String, Account> accounts = new HashMap<>();
    private int counter = 1000;

    public Account createAccount(String type, String name, double openingBalance) {
        String accNo = "ACC" + (++counter);
        Account acc = type.equalsIgnoreCase("savings")
                ? new SavingsAccount(accNo, name, openingBalance)
                : new CurrentAccount(accNo, name, openingBalance);
        accounts.put(accNo, acc);
        return acc;
    }

    public Account findAccount(String accNo) {
        Account acc = accounts.get(accNo);
        if (acc == null) throw new IllegalArgumentException("Account not found: " + accNo);
        return acc;
    }

    public void transfer(String fromNo, String toNo, double amount) throws InsufficientBalanceException {
        Account from = findAccount(fromNo);
        Account to = findAccount(toNo);
        from.withdraw(amount);   // throws if not allowed
        to.deposit(amount);
    }

    public Map<String, Account> getAllAccounts() { return accounts; }
}
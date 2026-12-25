package com.bank.app;

import java.util.Scanner;

import com.bank.exception.InsufficientBalanceException;
import com.bank.model.Account;
import com.bank.model.SavingsAccount;
import com.bank.service.BankService;

public class Main {
    public static void main(String[] args) {
        BankService bank = new BankService();

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n===== BANKING APP =====");
                System.out.println("1. Create account");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Check balance");
                System.out.println("6. Transaction history");
                System.out.println("7. Add interest (savings)");
                System.out.println("8. List all accounts");
                System.out.println("0. Exit");
                System.out.print("Choose: ");

                int choice;
                try {
                    choice = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid number.");
                    continue;
                }

                try {
                    switch (choice) {
                        case 1 -> {
                            System.out.print("Type (savings/current): ");
                            String type = sc.nextLine().trim();
                            System.out.print("Holder name: ");
                            String name = sc.nextLine().trim();
                            System.out.print("Opening balance: ");
                            double bal = Double.parseDouble(sc.nextLine().trim());
                            Account a = bank.createAccount(type, name, bal);
                            System.out.println("Created: " + a);
                        }
                        case 2 -> {
                            System.out.print("Account no: ");
                            String no = sc.nextLine().trim();
                            System.out.print("Amount: ");
                            double amt = Double.parseDouble(sc.nextLine().trim());
                            bank.findAccount(no).deposit(amt);
                            System.out.println("Deposit successful.");
                        }
                        case 3 -> {
                            System.out.print("Account no: ");
                            String no = sc.nextLine().trim();
                            System.out.print("Amount: ");
                            double amt = Double.parseDouble(sc.nextLine().trim());
                            bank.findAccount(no).withdraw(amt);
                            System.out.println("Withdrawal successful.");
                        }
                        case 4 -> {
                            System.out.print("From account: ");
                            String from = sc.nextLine().trim();
                            System.out.print("To account: ");
                            String to = sc.nextLine().trim();
                            System.out.print("Amount: ");
                            double amt = Double.parseDouble(sc.nextLine().trim());
                            bank.transfer(from, to, amt);
                            System.out.println("Transfer successful.");
                        }
                        case 5 -> {
                            System.out.print("Account no: ");
                            System.out.println(bank.findAccount(sc.nextLine().trim()));
                        }
                        case 6 -> {
                            System.out.print("Account no: ");
                            bank.findAccount(sc.nextLine().trim())
                                    .getTransactions()
                                    .forEach(System.out::println);
                        }
                        case 7 -> {
                            System.out.print("Account no: ");
                            Account a = bank.findAccount(sc.nextLine().trim());
                            if (a instanceof SavingsAccount s) {
                                s.addInterest();
                                System.out.println("Interest added.");
                            } else {
                                System.out.println("Only savings accounts earn interest.");
                            }
                        }
                        case 8 -> bank.getAllAccounts().values().forEach(System.out::println);
                        case 0 -> {
                            System.out.println("Thank you!");
                            return;
                        }
                        default -> System.out.println("Invalid choice.");
                    }
                } catch (InsufficientBalanceException | IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }
}
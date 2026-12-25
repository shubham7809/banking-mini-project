package app;

import java.util.Scanner;
import exception.InsufficientFundsException;
import exception.InsufficientSharesException;
import model.*;
import service.MarketService;
import service.TradingService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MarketService market = new MarketService();
        TradingService trading = new TradingService(market);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Starting virtual cash: ");
        Portfolio portfolio = new Portfolio(name, Double.parseDouble(sc.nextLine()));

        while (true) {
            System.out.println("\n===== STOCKSENSE.AI =====");
            System.out.println("1. View market");
            System.out.println("2. Buy");
            System.out.println("3. Sell");
            System.out.println("4. My portfolio");
            System.out.println("5. Trade history");
            System.out.println("6. Simulate next day");
            System.out.println("7. Analyze an asset");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1 -> market.getAll().values().forEach(System.out::println);
                    case 2 -> {
                        System.out.print("Symbol: ");
                        String s = sc.nextLine();
                        System.out.print("Quantity: ");
                        trading.buy(portfolio, s, Integer.parseInt(sc.nextLine()));
                        System.out.println("Buy order executed.");
                    }
                    case 3 -> {
                        System.out.print("Symbol: ");
                        String s = sc.nextLine();
                        System.out.print("Quantity: ");
                        trading.sell(portfolio, s, Integer.parseInt(sc.nextLine()));
                        System.out.println("Sell order executed.");
                    }
                    case 4 -> showPortfolio(portfolio);
                    case 5 -> portfolio.getTrades().forEach(System.out::println);
                    case 6 -> {
                        market.simulateNextDay();
                        System.out.println("Market moved to the next day.");
                    }
                    case 7 -> {
                        System.out.print("Symbol: ");
                        System.out.println(market.getAsset(sc.nextLine()).analyze());
                    }
                    case 0 -> {
                        System.out.println("Goodbye, " + portfolio.getOwnerName() + "!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (InsufficientFundsException | InsufficientSharesException e) {
                System.out.println("Trade failed: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showPortfolio(Portfolio p) {
        System.out.println("\nCash: Rs." + String.format("%.2f", p.getCash()));
        for (Holding h : p.getHoldings().values()) {
            System.out.printf("%-10s Qty: %-4d Avg: %-9.2f Now: %-9.2f P/L: %+.2f%n",
                    h.getAsset().getSymbol(), h.getQuantity(), h.getAvgBuyPrice(),
                    h.getAsset().getPrice(), h.getProfitLoss());
        }
        System.out.println("Total value: Rs." + String.format("%.2f", p.getTotalValue()));
    }
}
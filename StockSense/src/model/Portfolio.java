package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Portfolio {
    private final String ownerName;
    private double cash;
    private final Map<String, Holding> holdings = new HashMap<>();
    private final List<Trade> trades = new ArrayList<>();

    public Portfolio(String ownerName, double startingCash) {
        this.ownerName = ownerName;
        this.cash = startingCash;
    }

    public void withdrawCash(double amount) { cash -= amount; }
    public void depositCash(double amount)  { cash += amount; }

    public void addHolding(Asset asset, int qty) {
        Holding h = holdings.get(asset.getSymbol());
        if (h == null) {
            holdings.put(asset.getSymbol(), new Holding(asset, qty, asset.getPrice()));
        } else {
            h.addShares(qty, asset.getPrice());
        }
    }

    public void removeHolding(String symbol, int qty) {
        Holding h = holdings.get(symbol);
        h.removeShares(qty);
        if (h.getQuantity() == 0) holdings.remove(symbol);
    }

    public void addTrade(Trade t) { trades.add(t); }

    public int getQuantity(String symbol) {
        Holding h = holdings.get(symbol);
        return h == null ? 0 : h.getQuantity();
    }

    public double getTotalValue() {
        double total = cash;
        for (Holding h : holdings.values()) total += h.getCurrentValue();
        return total;
    }

    public String getOwnerName()               { return ownerName; }
    public double getCash()                    { return cash; }
    public Map<String, Holding> getHoldings()  { return holdings; }
    public List<Trade> getTrades()             { return trades; }
}
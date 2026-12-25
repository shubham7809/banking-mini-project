package service;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import model.*;

public class MarketService {
    private final Map<String, Asset> market = new LinkedHashMap<>();
    private final Random random = new Random();

    public MarketService() {
        // Dummy sample data (not real prices)
        add(new Stock("RELIANCE", "Reliance Industries", 2900, "Energy"));
        add(new Stock("TCS", "Tata Consultancy", 4100, "IT"));
        add(new Stock("INFY", "Infosys", 1800, "IT"));
        add(new Stock("HDFCBANK", "HDFC Bank", 1650, "Banking"));
        add(new Etf("NIFTYBEES", "Nifty 50 ETF", 260, 0.05));
    }

    private void add(Asset a) { market.put(a.getSymbol(), a); }

    public Asset getAsset(String symbol) {
        Asset a = market.get(symbol.toUpperCase());
        if (a == null) throw new IllegalArgumentException("Symbol not found: " + symbol);
        return a;
    }

    public Map<String, Asset> getAll() { return market; }

    // Simulates one trading day: each price moves by up to +/-3%
    public void simulateNextDay() {
        for (Asset a : market.values()) {
            double move = (random.nextDouble() - 0.5) * 0.06;
            double newPrice = Math.round(a.getPrice() * (1 + move) * 100.0) / 100.0;
            a.updatePrice(newPrice);
        }
    }
}

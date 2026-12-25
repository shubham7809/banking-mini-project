package service;

import exception.InsufficientFundsException;
import exception.InsufficientSharesException;
import model.*;

public class TradingService {
    private final MarketService market;

    public TradingService(MarketService market) {
        this.market = market;
    }

    public void buy(Portfolio p, String symbol, int qty) throws InsufficientFundsException {
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be positive");
        Asset a = market.getAsset(symbol);
        double cost = a.getPrice() * qty;
        if (p.getCash() < cost)
            throw new InsufficientFundsException("Need Rs." + cost + " but only Rs." + p.getCash() + " available");
        p.withdrawCash(cost);
        p.addHolding(a, qty);
        p.addTrade(new Trade(TradeType.BUY, a.getSymbol(), qty, a.getPrice()));
    }

    public void sell(Portfolio p, String symbol, int qty) throws InsufficientSharesException {
        if (qty <= 0) throw new IllegalArgumentException("Quantity must be positive");
        Asset a = market.getAsset(symbol);
        if (p.getQuantity(a.getSymbol()) < qty)
            throw new InsufficientSharesException("You own only " + p.getQuantity(a.getSymbol()) + " shares of " + a.getSymbol());
        p.depositCash(a.getPrice() * qty);
        p.removeHolding(a.getSymbol(), qty);
        p.addTrade(new Trade(TradeType.SELL, a.getSymbol(), qty, a.getPrice()));
    }
}
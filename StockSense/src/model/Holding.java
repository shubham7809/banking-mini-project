package model;

public class Holding {
	private final Asset asset;
	private int quantity;
	private double avgBuyPrice;
	
	public Holding(Asset asset, int quantity, double buyPrice ) {
		this.asset = asset;
		this.quantity = quantity;
		this.avgBuyPrice = buyPrice;
	}
	
	public void addShares(int qty, double price) {
		avgBuyPrice = (avgBuyPrice * quantity + price*qty)/ (quantity + qty) ;
		quantity += qty;
	}
	
	public void removeShares(int qyt ) {
		quantity -=quantity;
	}
	
	public Asset getAsset() {
		return asset;
	}
	public int getQuantity() {
		return quantity;
	}
	public double getAvgBuyPrice() {
		return avgBuyPrice; 
	}
	public double getInvestedValue() {
		return avgBuyPrice * quantity;
	}
	public double getCurrentValue() { 
		return asset.getPrice() * quantity; 
	}
	public double getProfitLoss() { 
		return getCurrentValue() - getInvestedValue();
	}
}

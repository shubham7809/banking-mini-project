package model;

public abstract class Asset implements Analyzable {
	private final String symbol;
	private final String name;
	private double price;
	private double previousPrice;
	
	public Asset(String symbol, String name, double price) {
		this.symbol = symbol;
		this.name = name;
		this.price = price;
		this.previousPrice = price;
	}
	
	public void updatePrice(double newPrice) {
		if(newPrice <=0 ) throw new IllegalArgumentException("Price must be positive");
		previousPrice = price;
		price = newPrice;
	}
	
	public double getChangePercent() {
		return (price - previousPrice) / previousPrice * 100;
	}
	
	public abstract String getAssetType();
	public abstract String getRiskLevel();
	
	public String getSymbol() { return symbol ;}
	public String getName() { return name ;}
	public double getPrice() { return price ;}
	
	@Override
	public String toString() {
		return String.format("%-10s %-22s %-6s Rs.%-9.2f %+.2f%%  Risk: %s", symbol, name, getAssetType(),price,getChangePercent(), getRiskLevel());
	}
}

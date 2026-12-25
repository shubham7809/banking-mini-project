package model;

public class Stock extends Asset {
	private final String sector;
	
	public Stock(String symbol, String name , double price , String sector) {
		super(symbol, name, price);
		this.sector = sector;
	}
	
	public String getSector() {
		return sector ;
	}
	
	@Override
	public String getAssetType() {
		return "STOCK";
	}
	@Override
	public String getRiskLevel() {
		return "HIGH";
	}
	@Override
	public String analyze() {
		double c = getChangePercent();
		String view = c > 2 ? "Strong uptrend" : c < -2 ? "Sharp fall" : "Stable";
		return getSymbol ()+ "(" + sector + "):" + view + "(" + String.format("%+.2f", c) + "%)";	
	}
}

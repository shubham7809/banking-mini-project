package model;

public class Etf extends Asset {
	private final double expenseRatio;
	
	public Etf(String symbol, String name , double price, double expenseRatio) {
		super(symbol , name, price);
		this.expenseRatio = expenseRatio;
	}
	
	@Override
	public String getAssetType() {
		return "Etf";
	}
	
	@Override
	public String getRiskLevel() {
		return "MEDIUM";
	}
	
	@Override
	public String analyze() {
		return getSymbol() + ": diversified fund , expense ratio " +  expenseRatio + "%, today" +String.format("%+,2f",getChangePercent()) + "%";
	}
}

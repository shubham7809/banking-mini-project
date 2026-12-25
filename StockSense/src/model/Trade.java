package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Trade {
	private final TradeType type;
	private final String symbol ;
	private final int quantity;
	private final double price;
	private final LocalDateTime time =  LocalDateTime.now();
	
	public Trade(TradeType type , String symbol, int quantity, double price) {
		this.type = type;
		this.symbol = symbol;
		this.quantity = quantity;
		this.price = price ;
	}
	
	@Override 
	public String toString() {
		return time.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")) + " | " + type + " | " +symbol + " | " + quantity +" @ " + price ; 
	}

}

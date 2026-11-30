package day19;

public enum Coffee {
	AMERICANO(2000),
	LATTE(3000),
	MOCHA(4500),
	CAPPUCCINO(5000);
	
	
	private final int price;
	
	Coffee(int price){
		this.price = price;
	}

	public int getPrice() {
		return price;
	}
	

	
}

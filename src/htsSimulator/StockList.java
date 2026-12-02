package htsSimulator;

import java.util.ArrayList;
import java.util.List;

public class StockList {
	// 주식의 종목을 관리하는 클래스
	private static final List<Stock> stocks = new ArrayList<>();

	public StockList() {
		super();
	}

	public static List<Stock> getStocks() {
		return stocks;
	}
	
	public static void addStock(Stock stock) {
        if (stock != null) {
            stocks.add(stock);
        }
    }	

	public Stock isStockExit(String strCode) {
		int index = stocks.indexOf(new Stock(strCode));
		if(index !=-1) return stocks.get(index);
		return null;
	}
}

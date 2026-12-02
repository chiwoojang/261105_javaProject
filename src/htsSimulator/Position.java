package htsSimulator;

import java.util.Objects;

public class Position {
	//- 주식코드, 보유량, 평균매수단가
	private String stockCode;
	private int stockNum;
	private double averagePrice;
	
	//생성자
	public Position() {
		super();
	}
	public Position(String stockCode) {
		super();
		this.stockCode = stockCode;
	}
	public Position(String stockCode, int stockNum, double averagePrice) {
		super();
		this.stockCode = stockCode;
		this.stockNum = stockNum;
		this.averagePrice = averagePrice;
	}
	
	// gettter, setter
	public String getStockCode() {
		return stockCode;
	}
	public void setStockCode(String stockCode) {
		this.stockCode = stockCode;
	}
	public int getStockNum() {
		return stockNum;
	}
	public void setStockNum(int stockNum) {
		this.stockNum = stockNum;
	}
	public double getAveragePrice() {
		return averagePrice;
	}
	public void setAveragePrice(double averagePrice) {
		this.averagePrice = averagePrice;
	}
	@Override
	public String toString() {
		return "Position [stockCode=" + stockCode + ", stockNum=" + stockNum + ", averagePrice=" + averagePrice + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(stockCode);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Position other = (Position) obj;
		return Objects.equals(stockCode, other.stockCode);
	}
	
	
	
	
}

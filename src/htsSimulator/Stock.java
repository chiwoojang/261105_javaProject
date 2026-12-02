package htsSimulator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Stock {
	/*
	 *    - 개요 : 개별주식 정보를 관리
   - 멤버변수 : 주식코드, 주식명, Price, 테마코드, List<Talking>, 주식수
	 * */
	
	private String stockCode; // 필수
	private String stockName; // 필수
	private Price stockPrice; // 필수
	private int issuedNum;   // 주식 발행량
	private List<String> themeCodes = new ArrayList<>();
	private List<Talking> talks = new ArrayList<>();
	private double upRandomRate=0.5; // 당일 가격 제너레이팅 시 상승 확률
	// 생성자
	
	public Stock() {
		super();
	}
	
	public Stock(String stockCode) {
		super();
		this.stockCode = stockCode;
	}	

	public Stock(String stockCode, String stockName, Price stockPrice, int issuedNum) {
		super();
		this.stockCode = stockCode;
		this.stockName = stockName;
		this.stockPrice = stockPrice;
		this.issuedNum = issuedNum;
	}
	
	// 메서드
	public void printStockInfoDetail() {
		ThemeList tl = new ThemeList();
		
		System.out.println("종목명 : " + stockName + "(" + stockCode+")");
		System.out.println("전일종가 : " + stockPrice.getYtClose() + " 원");
		System.out.println("현재가 : " + stockPrice.getClose() + " 원 ( " + stockPrice.updownPrice() + "원)");
		System.out.printf("등락율 : %4.2f %% \n",(stockPrice.updownRate()*100));
		System.out.println("시가총액 : " + marketCap() +" 천원");
		System.out.println("테마 : " + themeCodes);
//		for(String tCode : themeCodes) {
//			Theme t=null;
//			if((t = tl.isThemeExit(tCode))!=null) System.out.print(t.getThemeName()+" ");
//		}
		System.out.println("토론출력");
	}
	
	public void printStockInfoSimple() {
		System.out.println("종목명 : " + stockName+ "(" + stockCode+") 현재가 : "+ stockPrice.getClose() + " 원 ("
				+ stockPrice.updownPrice() + "원)");
	}	
	
	//시가총액 리턴하기 (천원단위)
	public int marketCap() {
		return (int)((stockPrice.getClose())*issuedNum*0.001);
	}
	
	// getter, setter	

	public String getStockCode() {
		return stockCode;
	}

	public void setStockCode(String stockCode) {
		this.stockCode = stockCode;
	}

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public Price getStockPrice() {
		return stockPrice;
	}

	public void setStockPrice(Price stockPrice) {
		this.stockPrice = stockPrice;
	}

	public int getIssuedNum() {
		return issuedNum;
	}

	public void setIssuedNum(int issuedNum) {
		this.issuedNum = issuedNum;
	}



	public List<Talking> getTalks() {
		return talks;
	}

	public void setTalks(List<Talking> talks) {
		this.talks = talks;
	}
	

	public double getUpRandomRate() {
		return upRandomRate;
	}

	public void setUpRandomRate(double upRandomRate) {
		this.upRandomRate = upRandomRate;
	}



	public List<String> getThemeCodes() {
		return themeCodes;
	}

	public void setThemeCodes(List<String> themeCodes) {
		this.themeCodes = themeCodes;
	}
	
	

	@Override
	public String toString() {
		return "Stock [stockCode=" + stockCode + ", stockName=" + stockName + ", stockPrice=" + stockPrice
				+ ", issuedNum=" + issuedNum + ", themeCodes=" + themeCodes + ", talks=" + talks + ", upRandomRate="
				+ upRandomRate + "]";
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
		Stock other = (Stock) obj;
		return Objects.equals(stockCode, other.stockCode);
	}




}

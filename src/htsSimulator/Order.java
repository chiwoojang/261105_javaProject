package htsSimulator;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

public class Order {
	
	//- 멤버변수 : 주문번호, 증권사, 계좌번호, 종목코드, 매매구분, 가격, 수량, 체결/미체결/취소, 체결시간, 주문시간
	private int orderNum;
	private String securityName;
	private String accountNum;
	private String stockCode;
	private String orderType;
	private int orderPrice;
	private int orderVol;
	private String orderStatus;
	private LocalTime transactionTime;
	private LocalTime orderTime;
	
	public Order() {
		super();
	}
	
	public Order(int orderNum) {
		super();
		this.orderNum = orderNum;
	}

	public Order(int orderNum, String securityName, String accoutNum, String stockCode, String orderType,
			int orderPrice, int orderVol, String orderStatus, LocalTime transactionTime, LocalTime orderTime) {
		super();
		this.orderNum = orderNum;
		this.securityName = securityName;
		this.accountNum = accoutNum;
		this.stockCode = stockCode;
		this.orderType = orderType;
		this.orderPrice = orderPrice;
		this.orderVol = orderVol;
		this.orderStatus = orderStatus;
		this.transactionTime = transactionTime;
		this.orderTime = orderTime;
	}

//	public Order(int orderNum2, String securityName2, String accoutNum2, String stockCode2, String orderType2,
//			int close, int orderVol2, String orderStatus2, LocalDate now, LocalDate now2) {
//		// TODO Auto-generated constructor stub
//	}
	
	// 메서드
	public void printOrder() {

		System.out.printf("%6d | %-15s | %6s | %6s | %4s | %10d | %6d | %3s | %tR | %tR \n"
				,orderNum,securityName,accountNum,stockCode,orderType,orderPrice,orderVol
				,orderStatus,transactionTime,orderTime);
	}

	public int getOrderNum() {
		return orderNum;
	}

	public void setOrderNum(int orderNum) {
		this.orderNum = orderNum;
	}

	public String getSecurityName() {
		return securityName;
	}

	public void setSecurityName(String securityName) {
		this.securityName = securityName;
	}

	public String getAccountNum() {
		return accountNum;
	}

	public void setAccountNum(String accoutNum) {
		this.accountNum = accoutNum;
	}

	public String getStockCode() {
		return stockCode;
	}

	public void setStockCode(String stockCode) {
		this.stockCode = stockCode;
	}

	public String getOrderType() {
		return orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public int getOrderPrice() {
		return orderPrice;
	}

	public void setOrderPrice(int orderPrice) {
		this.orderPrice = orderPrice;
	}

	public int getOrderVol() {
		return orderVol;
	}

	public void setOrderVol(int orderVol) {
		this.orderVol = orderVol;
	}

	public String getOrderStatus() {
		return orderStatus;
	}

	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}





	public LocalTime getTransactionTime() {
		return transactionTime;
	}

	public void setTransactionTime(LocalTime transactionTime) {
		this.transactionTime = transactionTime;
	}

	public LocalTime getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(LocalTime orderTime) {
		this.orderTime = orderTime;
	}
	
	
	

	@Override
	public String toString() {
		return "Order [orderNum=" + orderNum + ", securityName=" + securityName + ", accoutNum=" + accountNum
				+ ", stockCode=" + stockCode + ", orderType=" + orderType + ", orderPrice=" + orderPrice + ", orderVol="
				+ orderVol + ", orderStatus=" + orderStatus + ", transactionTime=" + transactionTime + ", orderTime="
				+ orderTime + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(Integer.valueOf(orderNum));
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Order other = (Order) obj;
		return orderNum == other.orderNum;
	}
	
	
	

}

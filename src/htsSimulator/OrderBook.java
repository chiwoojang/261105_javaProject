package htsSimulator;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderBook {
	/*
	 * 	//- 멤버변수 : 주문번호, 증권사, 계좌번호, 종목코드, 매매구분, 가격, 수량, 체결/미체결/취소, 체결시간, 주문시간
	private int orderNum;
	private String securityName;
	private String accoutNum;
	private String stockCode;
	private String orderType;
	private int orderPrice;
	private int orderVol;
	private String orderStatus;
	private LocalDate transactionDate;
	private LocalDate orderDate;
	 * */
	
	private Scanner scan;
	private static int orderIndex;
	private List<Order> orderList= new ArrayList<>();
	private StockList sl = new StockList();
	private List<Stock> stocks = sl.getStocks();
	private Customer me;
	
	public OrderBook() {
		super();
		orderBasicAdd();
	}
	
	public OrderBook(Customer me,Scanner scan) {
		super();
		this.me = me;
		this.scan = scan;
		orderBasicAdd();
	}
	
	public OrderBook(List<Order> orderList) {
		super();
		this.orderList = orderList;
		orderBasicAdd();
	}
	
	// 메서드
	/*
	 * public Order(int orderNum, String securityName, String accoutNum, String stockCode, String orderType,
			int orderPrice, int orderVol, String orderStatus, LocalDate transactionDate, LocalDate orderDate) {
	 * */
	public void orderBasicAdd() {
		orderList.add(new Order(0,"키움증권","1001","s001","매수",stocks.get(0).getStockPrice().getClose(),2,"체결",LocalTime.now(),LocalTime.now()));
		orderList.add(new Order(1,"키움증권","1001","s002","매수",stocks.get(1).getStockPrice().getClose(),1,"미체결",null,LocalTime.now()));
		orderList.add(new Order(2,"키움증권","1001","s003","매수",stocks.get(2).getStockPrice().getClose(),3,"취소",null,LocalTime.now()));
		orderList.add(new Order(3,"키움증권","1001","s004","매수",stocks.get(3).getStockPrice().getClose(),4,"체결",LocalTime.now(),LocalTime.now()));
		orderList.add(new Order(4,"키움증권","1001","s005","매수",stocks.get(4).getStockPrice().getClose(),6,"미체결",null,LocalTime.now()));
		orderList.add(new Order(5,"키움증권","1001","s006","매수",stocks.get(5).getStockPrice().getClose(),7,"취소",null,LocalTime.now()));
		orderList.add(new Order(6,"키움증권","1001","s007","매수",stocks.get(6).getStockPrice().getClose(),10,"체결",LocalTime.now(),LocalTime.now()));
		orderList.add(new Order(7,"키움증권","1001","s008","매수",stocks.get(7).getStockPrice().getClose(),15,"체결",LocalTime.now(),LocalTime.now()));
		orderList.add(new Order(8,"키움증권","1001","s009","매수",stocks.get(8).getStockPrice().getClose(),20,"미체결",null,LocalTime.now()));
		orderList.add(new Order(9,"키움증권","1001","s010","매수",stocks.get(9).getStockPrice().getClose(),21,"미체결",null,LocalTime.now()));
		orderIndex = orderList.size();
	}
	
	// 주문체결
	public void transactDeal(Customer customer,Order order) {
		System.out.println("거래를 체결시키고, 보유수량 및 평균단가 수정");
	}
	
	// 신규주문 - 고객정보 주문정보를 신규로 추가
	public void orderNew() {
		System.out.println("종목코드 입력 > ");
		String stockCode = scan.next();
		int index = stocks.indexOf(new Stock(stockCode));
		if(index!=-1) {
			Stock stock = stocks.get(index);
			System.out.println("주문타입 입력 (1.매수, 2.매도) >");
			int oType = scan.nextInt();
			if(oType<1 || oType >2) {
				System.out.println("주문타입 오류");
				return;
			}
			stock.printStockInfoSimple();
			System.out.println("주문가격 입력 > ");
			int orderPrice = scan.nextInt();
			if(stock.getStockPrice().isOverLimitPrice(orderPrice)) {
				System.out.println("주문가격 오류");
				return;
			}
			
			System.out.println("주문수량 입력 > ");
			int orderVol = scan.nextInt();
			if(orderVol <=0) {
				System.out.println("주문수량 입력 오류");
			}
			
			String securityName=me.getSecurityName();
			String accountNum=me.getAccountNumber();
//			String stockCode;
			String orderType=oType==1?"매수":"매도";
//			int orderPrice = p;
			String orderStatus = "미체결";
//			LocalDate transactionDate;
			LocalTime orderTime=LocalTime.now();		
			Order o = new Order(orderIndex,securityName,accountNum,stockCode,orderType,orderPrice,orderVol
					,orderStatus,null,orderTime);
			orderList.add(o);
			orderIndex++;
			transactDeal(me,o);
		}
	}
	
	// 기존주문 수정
	public void orderModify() {
		System.out.println("주문번호 > ");
		int orderNum = scan.nextInt();
		Order o;
		if((o = orderSearch(orderNum))!=null) {
			if("미체결".equals(o.getOrderStatus())) {
				String stockCode = o.getStockCode();
				int index = stocks.indexOf(new Stock(stockCode));
				Stock stock = stocks.get(index);
				System.out.println(stock.getStockName()+", 현재가 : "+
						stock.getStockPrice().getClose()+ ", 주문수량 : "+o.getOrderVol() + "주");
				System.out.println("수정가격 > ");
				int modifiedPrice = scan.nextInt();
				o.setOrderPrice(modifiedPrice);
				o.setOrderTime(LocalTime.now());
				transactDeal(me,o);
				return;
				
			}else {
				System.out.println("해당 주문은 수정할 수 없습니다.");
				return;
			}
		}
		System.out.println("주문번호가 없습니다.");
	}
	
	// 기존주문 취소
	public void orderCancel() {
		System.out.println("주문번호 > ");
		int orderNum = scan.nextInt();
		Order o;
		if((o = orderSearch(orderNum))!=null) {
			if("미체결".equals(o.getOrderStatus())) {
				String stockCode = o.getStockCode();
				int index = stocks.indexOf(new Stock(stockCode));
				Stock stock = stocks.get(index);
				System.out.println(stock.getStockName()+", 현재가 : "+
						stock.getStockPrice().getClose()+ ", 주문수량 : "+o.getOrderVol() + "주");
				System.out.println("취소하시겠습니까? (y/n) > ");
				String isCancel = scan.next().toLowerCase();
				if("y".equals(isCancel)) {
					o.setOrderStatus("취소");
					o.setOrderTime(LocalTime.now());
					return;
				}				
			}else {
				System.out.println("해당 주문은 취소할 수 없습니다.");
				return;
			}
		}
		System.out.println("주문번호가 없습니다.");		
	}	
	
	// 주문객체 반환
	public Order orderSearch(int orderNum) {
		int index = orderList.indexOf(new Order(orderNum));
		if(index!=-1) {
			return orderList.get(index);
		}
		return null;
		
	}
	
	// 주문정보 기록
	public void orderLog() {
		
		
	}
	
	// 수정/취소주문 확인
	public void isModify() {
		System.out.println("1.주문수정 | 2.주문취소 | 3.메뉴복귀");
		int choice = scan.nextInt();
		if(choice<1 || choice >2) return;
		switch(choice) {
		case 1 : orderModify(); break;
		case 2 : orderCancel(); break;
		default : break;
		}
	}
	
	// 내 주문번호 출력
	public void myOrderList(String orderStatus) {
		if(orderStatus==null) {
			return;
		}
		
		String securityName = me.getSecurityName();
		String accountNum = me.getAccountNumber();
		
		System.out.printf("%6s| %-15s | %4s | %4s | %3s | %8s | %5s | %3s | %4s | %4s \n"
				,"주문번호","증권사","계좌번호","주식코드","주문","주문가격","주문수량"
				,"상태","체결시간","주문시간");
		System.out.println("-----------------------------------------------------------------------------");
		
		switch(orderStatus) {
		case "전체" : 
			orderList.stream()
				.filter(n-> n.getSecurityName().equals(securityName))
				.filter(n-> n.getAccountNum().equals(accountNum))
				.forEach(n->n.printOrder());
			isModify();
			break;
		case "체결" : 
			orderList.stream()
			.filter(n-> n.getSecurityName().equals(securityName))
			.filter(n-> n.getAccountNum().equals(accountNum))
			.filter(n-> "체결".equals(n.getOrderStatus()))
			.forEach(n->n.printOrder());
			break;
		case "미체결" : 
			orderList.stream()
			.filter(n-> n.getSecurityName().equals(securityName))
			.filter(n-> n.getAccountNum().equals(accountNum))
			.filter(n-> "미체결".equals(n.getOrderStatus()))
			.forEach(n->n.printOrder());
			isModify();
			break;
		default :
			System.out.println("주문 타입 미지정");
			break;
		}
		
	}
	
	
	
	
	public static int getOrderIndex() {
		return orderIndex;
	}
	public static void setOrderIndex(int orderIndex) {
		OrderBook.orderIndex = orderIndex;
	}
	public List<Order> getOrderList() {
		return orderList;
	}
	public void setOrderList(List<Order> orderList) {
		this.orderList = orderList;
	}
	@Override
	public String toString() {
		return "OrderBook [orderList=" + orderList + "]";
	}

	
}

package htsSimulator;

import java.util.Scanner;

public class StockOrderController {
	
	// 생성자
	private final Scanner scan;
	public StockOrderController(Scanner scan) {
		this.scan = scan;
	}
	
	private Order order;
	private SecurityList sec = new SecurityList();
	private Customer mySecurity = sec.getMysecurity();
	private OrderBook orderBook;
	
	
	// 서브 메뉴 컨트롤
	/*
	 * 3.2 주식주문 - 주식주문, 체결내역보기, 미체결내역 보기, 주문수정, 주문삭제
	 * 
	 * */
	public void run() {
//		System.out.println("주식주문 메뉴 컨트롤");
		orderBook = new OrderBook(mySecurity,scan);
		while(true) {
			
			try {
				// 메뉴출력
				System.out.print("주식주문 : ");
				System.out.println("1.주식주문 | 2.주문내역 | 3.체결내역 | 4.미체결내역 | 5.Exit ");
				System.out.println("------------------------------------------------------------------");
				System.out.print("메뉴입력 > ");
				
				// 메뉴입력
				int menu = scan.nextInt();
				// Exit처리
				if(menu==5) return;			
				// 메뉴처리
				switch(menu) {
				case 1: orderBook.orderNew(); break;
				case 2: orderBook.myOrderList("전체");break;
				case 3: orderBook.myOrderList("체결");break;
				case 4: orderBook.myOrderList("미체결");break;
				default : System.out.println("없는 메뉴입니다.");break;	
				}
				
			} catch (Exception e) {
				System.out.println("메뉴입력이 잘못되었습니다.");;
				scan.nextLine();			
			}
		}
	}

}

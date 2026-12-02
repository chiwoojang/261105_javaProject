package htsSimulator;

import java.util.Scanner;

public class StockOrderController {
	
	// 생성자
	private final Scanner scan;
	public StockOrderController(Scanner scan) {
		this.scan = scan;
	}
	
	
	// 서브 메뉴 컨트롤
	/*
	 * 3.2 주식주문 - 주식주문, 체결내역보기, 미체결내역 보기, 주문수정, 주문삭제
	 * 
	 * */
	public void run() {
//		System.out.println("주식주문 메뉴 컨트롤");
		while(true) {
			
			try {
				// 메뉴출력
				System.out.print("주식주문 : ");
				System.out.println("1.주식주문 | 2.주문수정 |3.주문삭제 |4.체결내역 |5.미체결내역 |6.Exit ");
				System.out.println("------------------------------------------------------------------");
				System.out.print("메뉴입력 > ");
				
				// 메뉴입력
				int menu = scan.nextInt();
				// Exit처리
				if(menu==6) return;			
				// 메뉴처리
				switch(menu) {
				case 1: break;
				case 2: break;
				case 3: break;
				case 4: break;
				case 5: break;
				default : System.out.println("없는 메뉴입니다.");break;	
				}
				
			} catch (Exception e) {
				System.out.println("메뉴입력이 잘못되었습니다.");;
				scan.nextLine();			
			}
		}
	}

}

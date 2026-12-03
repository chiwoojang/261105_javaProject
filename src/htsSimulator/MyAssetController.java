package htsSimulator;

import java.util.Scanner;

//import bankT.Bank;

public class MyAssetController {
	
	// 생성자
	private final Scanner scan;
	public MyAssetController(Scanner scan) {
		this.scan = scan;
	}
	

	// 서브 메뉴 컨트롤
	
	/*
	 * 자산관리 - 계정관리, 잔고평가, 손익평가, 입출금
	 * */
	public void run() {
//		System.out.println("자산관리 메뉴 컨트롤");
		
		BankingController bc = new BankingController(scan);
		
		while(true) {
			
			try {
				
				// 메뉴출력
				System.out.print("자산관리 : ");
				System.out.println("1.계정보기(미완) | 2.잔고평가(미완) |3.손익평가(미완) |4.뱅킹 |5.Exit ");
				System.out.println("------------------------------------------------------------------");
				System.out.print("메뉴입력 > ");
				
				// 메뉴입력
				int menu = scan.nextInt();
				// Exit처리
				if(menu==5) return;			
				// 메뉴처리
				switch(menu) {
				case 1: break;
				case 2: break;
				case 3: break;
				case 4: bc.run(); break;
				default : System.out.println("없는 메뉴입니다.");break;	
				}			
				
			} catch (Exception e) {
				System.out.println("메뉴입력이 잘못되었습니다.");;
				scan.nextLine();
			}
		}
	}
}

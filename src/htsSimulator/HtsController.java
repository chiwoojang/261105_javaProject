package htsSimulator;

import java.util.Scanner;

public class HtsController {
	/*
	 * 3. 메뉴관리
 3.1 주식정보 - 개별주식정보, 종목리스트 , 테마정보, 관심종목  
 3.2 주식주문 - 주식주문, 체결내역보기, 미체결내역 보기, 주문수정, 주문삭제
 3.3 자산관리 - 계정관리, 잔고평가, 손익평가, 입출금
 3.4 로그아웃  
	 * 
	 * 4.7 BankingController
 4.8 StockInfoController
   - 주식종합정보를 보여 주는 메서드 집합
   - 메서드 : 시가총액순, 등락율상위, 거래량상위, 테마상위
 4.9 MyAssetController
  4.10 StockOrderController
	 * */
	// HTS 메인화면 제어
	private final Scanner scan;
	private PriceGenerator pg=new PriceGenerator();
	
	public HtsController(Scanner scan) {
		this.scan = scan;
	}
	
	// HTS 메인화면 메뉴관리
	public void run() {
		// HTS 초기 구성값 로딩 (주식정보, 테마정보, 고객정보 등등)
		HtsLoader hl = new HtsLoader(scan);
		hl.load();
		pg.start();
		
		
		while(true) {
			
			StockInfoController sic = new StockInfoController(scan);
			StockOrderController soc = new StockOrderController(scan);
			MyAssetController mac = new MyAssetController(scan);
			
			
			try {
				// 메인 메뉴 구성부		
				System.out.println("--------------- HTS 메인메뉴 -------------------");
				System.out.println("1. 주식정보 | 2. 주식주문(미개발) | 3. 자산관리 | 4. 끝내기");
				System.out.println("---------------------------------------------");
				
				// 메뉴받고
				int menu = scan.nextInt();
				// 종료 시 종료처리
				if(menu==4) {
					// 스레도도 종료해야 함
					pg.setIsStop(true);
					System.out.println("-- 이용해 주셔서 감사합니다 --");
					break;
					
				}
				// 메뉴처리 - 각 서브 컨트롤러 가동
				switch(menu) {
				case 1 : sic.run(); break;
				case 2 : soc.run(); break;
				case 3 : mac.run(); break;
				default : System.out.println("메뉴선택이 잘못되었습니다.");
				}
				
				
			} catch (Exception e) {
				System.out.println("메뉴입력이 잘못되었습니다.");;
				scan.nextLine();
			}
		}
		
	}
}

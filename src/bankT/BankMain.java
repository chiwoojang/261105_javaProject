package bankT;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		// 실행
		Scanner scan = new Scanner(System.in);
		BankController bc = new BankController();
		
		// 은행설정
		bc.addBank();
		// 고객등록
		bc.addCustomer();
		
		// 내계좌 설정
		bc.myBank(scan);
		
		try {
			while(true) {
				System.out.println("-- 출납업무 프로그램 --");
				System.out.println("1.입금|2.송금|3.송금|4.내계좌확인|5.종료");
				System.out.println("선택 > ");
				int choice = scan.nextInt();
				
				if(choice==5) break;
				
				switch(choice) {
				case 1: bc.deposit(scan); break;
				case 2: bc.withdraw(scan); break;
				case 3: bc.transfer(scan); break;
				case 4: bc.accountPrint(); break;
				default : System.out.println("잘못된 메뉴입니다.");
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		System.out.println("-- 종료 --");
		
		scan.close();

	}

}

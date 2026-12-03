package htsSimulator;

//import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankingController {
	// bank => List<Customer>
	private final Scanner scan;
	
	private List<Security> securityList = SecurityList.getSecuritylist(); // 전체계좌
	private Customer mySecurity = SecurityList.getMysecurity();
	
	public BankingController(Scanner scan) {
		this.scan = scan;
	}
	
	public void run() {

		while(true) {
			try {
				
				System.out.println("-- 출납업무 프로그램 --");
				System.out.println("1.입금|2.출금|3.송금|4.내계좌확인|5.종료");
				System.out.println("선택 > ");
				int choice = scan.nextInt();
				
				if(choice==5) break;
				
				switch(choice) {
				case 1: deposit(); break;
				case 2: withdraw(); break;
				case 3: transfer(); break;
				case 4: accountPrint(); break;
				default : System.out.println("잘못된 메뉴입니다.");
				}
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		
	}

	public void deposit() {
		System.out.println("금액>");
		int amount = scan.nextInt();
		// myBank의 입금 메서드 호출 => 처리
		mySecurity.deposit(amount);
	}
	public void withdraw() {
		//개인별 출금
		System.out.println("현재잔액 : " + mySecurity.getBalance());
		System.out.println("금액>");
		int amount = scan.nextInt();
		// myBank의 입금 메서드 호출 => 처리
		mySecurity.withdraw(amount);		
	}
	
	public void transfer() {
		// 송금(이체)
		System.out.println("송금할 계좌번호 / 증권사 입력 >");
		Customer to = searchAccount();
		if(to == null) {
			System.out.println("존재하지 않습니다.");
		}
		System.out.println("현재잔액 : " + mySecurity.getBalance());
		System.out.println("금액>");
		int amount = scan.nextInt();	
		mySecurity.transfer(to, amount);
	}
	
	public void accountPrint() {
//		System.out.println(myBank);
		mySecurity.showAccountInfo();
	}
	
	public Customer searchAccount() {
		// 계좌 찾기
		System.out.println("증권사 > (1.키움증권 2.미래에셋증권)");
		int num = scan.nextInt();
		if(num <1 || num >2) {
			System.out.println("증권사 선택 오류!!");
			return null;
		}
//		String bank = num==1?"키움증권":"미래에셋증권";
		System.out.println("계좌번호 > ");
		String account = scan.next();
		
		Customer c = securityList.get(num-1).findCustomer(account);
		return c;
//		if(c==null) {
//			System.out.println("해당 계좌가 존재하지 않습니다.");
//			return;
//		}		
	}
	
}

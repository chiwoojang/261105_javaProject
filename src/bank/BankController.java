package bank;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankController {

	private final Scanner scan;
	private List<Customer> customers = new ArrayList<>();
	
	/*
	 *  우리은행
 - 홍길동 1001 100000
 - 김미선 1002 200000
 - 이순신 1003 100000
 
신한은행
 - 홍길동 2001 50000
 - 김미선 2002 100000
 - 짱구 2003 6000
	 * */
	
	{
		customers.add(new Customer(Bank.우리은행,"홍길동","1001",100000));
		customers.add(new Customer(Bank.우리은행,"김미선","1002",200000));
		customers.add(new Customer(Bank.우리은행,"이순신","1003",100000));
		customers.add(new Customer(Bank.신한은행,"홍길동","2001",50000));
		customers.add(new Customer(Bank.신한은행,"김미선","2002",100000));
		customers.add(new Customer(Bank.신한은행,"짱구","2003",6000));
		customers.add(new Customer(Bank.신한은행,"본인","2004",100000));
	}
	
	
	public BankController(Scanner scan) {
			this.scan = scan;
	}
	
	public void run() {
		
		while(true) {
			// 일단 어느계좌로 들어갈 지 선택
			System.out.println("아래 계좌 중 어느 계좌로 로그인 하시겠습니까?");
			int cnt = 0;
			for(Customer c : customers) {
				cnt++;
				System.out.println(cnt + ". "+c.infoAccount());
			}
			System.out.println("-----------------");
			int customerNo = scan.nextInt();
			Customer me = customers.get(customerNo-1);
			
			
			System.out.println("1. 입금 | 2. 출금 | 3. 송금 | 4. 입출금내역 | 5. 종료");
			int menu = scan.nextInt();
			if(menu==5) {
				System.out.println("- 작업 종료 -");
				return;
			}
			switch(menu) {
			case 1: processPutMoney(me); break;
			case 2: processDrawMoney(me); break;
			case 3: processSendMoney(me); break;
			case 4: processPrintAccount(me); break;
			default : System.out.println("해당 작업이 없습니다");break;
			}
		}
		
	}
	
	

	public void processPrintAccount(Customer me) {
		// TODO Auto-generated method stub
		System.out.println(me + "출력");
		
	}

	public void processSendMoney(Customer me) {
		// TODO Auto-generated method stub
		
		System.out.println(me + "송금");
	}

	public void processDrawMoney(Customer me) {
		// TODO Auto-generated method stub
		System.out.println(me + "출금");
		
	}

	public void processPutMoney(Customer me) {
		// TODO Auto-generated method stub
		System.out.println(me + "입금");
		
	}
}

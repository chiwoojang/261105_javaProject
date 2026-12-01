package bank;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankController {

	private final Scanner scan;
	private List<Customer> customers = new ArrayList<>();
	
	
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
		try {			
			balanceMatch(me);
		} catch (IOException e) {
			System.out.println("저장파일에 문제가 있습니다.");
			scan.nextLine();
		} catch (Exception e) {
			e.printStackTrace();
			scan.nextLine();
		}
		
		while(true) {
			
			try {
			
				System.out.println("1. 입금 | 2. 출금 | 3. 송금 | 4. 입출금내역 | 5. 종료");
				int menu = scan.nextInt();
				System.out.println("-------------------------------------------------");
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
				System.out.println("-------------------------------------------------");
			} catch (IOException e) {
				// TODO: handle exception
				System.out.println("입력이 잘못되었습니다.");
				scan.nextLine();
			} catch (Exception e) {
				// TODO: handle exception
				System.out.println("프로그램이 정상작동하지 않았습니다.");
				scan.nextLine();
			}
			
		}
		
	}
	
	// 계좌 로그인 시 계좌내역 파일을 읽어들여 balance를 맞춰준다.
	public void balanceMatch(Customer me) throws IOException {
		
		//file2.exists();
		//file2.createNewFile();  -> 직접 파일 만들기
		
		File file1 = new File("D:\\AIWeb_261102_jjh\\java_workspace\\javaProject");
		String account = strAccount(me);
		File file2 = new File(file1,File.separator+account+".txt");
		
		if(!file2.exists()) {
			return;
		}
		
		BufferedReader br = new BufferedReader(new FileReader(file2));
		String lastline="";
		while(true) {
			String line = br.readLine();
			if(line!=null) {
				lastline = line;
			}
			if(line==null) {
				break;
			}
			
		}
//		System.out.println(lastline);
		String[] accountInfo = lastline.split(",",-1);
//		System.out.println(Arrays.toString(accountInfo));
//		System.out.println(accountInfo.length);
//		System.out.println(accountInfo[0]+","+accountInfo[1]+","+accountInfo[2]);
//		System.out.println(Long.parseLong(accountInfo[1]));
		me.setBalance(Long.parseLong(accountInfo[2]));
		
		
		br.close();
	}
	
	public void writeTransaction(String account, String transaction) throws IOException {
		File file1 = new File("D:\\AIWeb_261102_jjh\\java_workspace\\javaProject");
		File file2 = new File(file1,File.separator+account+".txt");
		BufferedWriter br = new BufferedWriter(new FileWriter(file2,true));
		br.write(transaction+"\n");
		br.close();
	}
	
	public String strAccount(Customer me) {
		String account = me.getBank()+me.getAccount();
		
		return account;
	}
	

	public void processPutMoney(Customer me) throws IOException {
		// TODO Auto-generated method stub
//		System.out.println(me + "입금");
		
		// me 계좌 받았음. 본 계좌에서 처리
		
		// 입금 금액 입력 받기
		System.out.println("입금 금액을 입력해 주세요.>");
		int money = scan.nextInt();
		if(money<=0) {
			System.out.println("입금금액이 잘못되었습니다.");
			return;
		}
		
		// 입금처리 하고 -> Customer 객체 메서드 사용
		me.putMoney(money);
		// 입금내역 로그작성
		String transaction = "입금," + money + "," + me.getBalance();
		// 계좌 파일에 써 넣는다.
		String account = strAccount(me);
		writeTransaction(account, transaction);
		
	}

	public void processDrawMoney(Customer me) throws IOException {
		// TODO Auto-generated method stub
//		System.out.println(me + "출금");
		
		// me 계좌 받았음. 본 계좌에서 처리
		
		// 출금금액 입력 받음
		System.out.println("출금 금액을 입력해 주세요.(잔고:"+me.getBalance() +") >");
		int money = scan.nextInt();
		if(money<=0) {
			System.out.println("출금금액이 잘못되었습니다.");
			return;
		}		
		
		// 처리 하고 -> Customer 객체 메서드 사용
		me.drawMoney(money);
		
		// 출금내역 로그작성  : 입금 금액  잔고
		String transaction = "출금," + money + "," + me.getBalance();
		// 계좌 파일에 써 넣는다.
		String account = strAccount(me);
		writeTransaction(account, transaction);		
		// 계좌 파일에 써 넣는다.		
		
	}
	
	public void processSendMoney(Customer me) throws IOException {
		// TODO Auto-generated method stub
		
//		System.out.println(me + "송금");
		
		// me로 송금주체 지정되어 있고,
		
		// 이체할 대상의 은행 account 입력 -> 존재 여부 확인
		System.out.println("은행을 선택해 주세요.(1.우리은행 2. 신한은행) >");
		int intBank = scan.nextInt();
		Bank b;
		switch(intBank) {
		case 1: b=Bank.우리은행; break;
		case 2: b=Bank.신한은행; break;
		default : System.out.println("은행선택이 잘못 되었습니다."); return;
		}
		System.out.println("계좌번호를 입력하세요 >");
		String strAccount = scan.next();
		
		int idxCustomer = customers.indexOf(new Customer(b,strAccount)); 
		if(idxCustomer==-1) {
			System.out.println("송금할 계좌가 없습니다.");
			return;
		}
		Customer receiveCustomer = customers.get(idxCustomer);
		System.out.println("예금주 : " +receiveCustomer.getName());
				
		// 이체 금액 입력 받고 -> 이체 가능여부 확인
		System.out.println("이체 금액을 입력해 주세요.(잔고:"+me.getBalance() +") >");
		int money = scan.nextInt();
		if(money<=0) {
			System.out.println("출금금액이 잘못되었습니다.");
			return;
		}			
		
		// 내 계좌에서 송금 프로세스 진행 -> Customer 메서드 사용
		me.sendMoney(money);		
		// 로그 생성 후 내계좌 기록에 쓰기 : me -> 대상 이체 : 금액  잔고
		String transaction = me.getName()+"->"+receiveCustomer.getBank() + ":"+receiveCustomer.getName()+"," + money + "," + me.getBalance();
		// 계좌 파일에 써 넣는다.
		String account = strAccount(me);
		writeTransaction(account, transaction);			
		// 대상 계좌에 수신 프로세스 진행 -> Customer 메서드 사용
		receiveCustomer.receiveMoney(money);
		// 로그 생성 후 대상 계좌 기록에 쓰기 : 대상 <- me 이체 : 금액  잔고
		transaction = receiveCustomer.getName()+"<-"+me.getBank() + ":"+me.getName()+"," + money + "," + receiveCustomer.getBalance();
		// 계좌 파일에 써 넣는다.
		account = strAccount(receiveCustomer);
		writeTransaction(account, transaction);			
		
	}


	
	public void processPrintAccount(Customer me) throws IOException {
		// TODO Auto-generated method stub
//		System.out.println(me + "출력");
		
		File file1 = new File("D:\\AIWeb_261102_jjh\\java_workspace\\javaProject");
		File file2 = new File(file1,File.separator+me.getBank()+me.getAccount()+".txt");
		
		if(!file2.exists()) {
			System.out.println("--- 입출금 내역이 없습니다. ---");
			return;
		}
		
		BufferedReader br = new BufferedReader(new FileReader(file2));
		while(true) {
			String line = br.readLine();
			if(line==null) {
				br.close();
				return;
			}
			if(line.length()>0) {
				String[] arrInfo = line.split(",",-1);
				System.out.printf("%15s\t%10s%10s",arrInfo[0],arrInfo[1],arrInfo[2]);
				System.out.println();
			}
		}
		
	}
	
}

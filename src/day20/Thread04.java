package day20;

class Bank{
	private int money=500000;
	
	// 입금 (동기화)
	public synchronized void saveMoney(int money) {
		int m = this.money;
		System.out.println("입금전 잔액 : "+m);
		System.out.println("입금금액  " + money);
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.money = m+money;
		System.out.println("입금 후 잔액 : " + this.money);
	}
	
	// 출금
	public synchronized void minusMoney(int money) {
		int m = this.money;
		System.out.println("출금 전 잔액 : " + m);
		System.out.println("출금금액  " + money);
		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		this.money = m-money;
		System.out.println("출금 후 잔액 : " + this.money);
	}

	public int getMoney() {
		return money;
	}

	public void setMoney(int money) {
		this.money = money;
	}
	
}

class Hong extends Thread{

	// 계좌 사용자
	// 입금
	@Override
	public void run() {
//		System.out.println("입금 전 잔액 : " + Thread04.mybank.getMoney());
//		System.out.println("홍길동님 > 10000원 입금합니다.");
		Thread04.mybank.saveMoney(10000);
//		System.out.println("입금 후 잔액 : " + Thread04.mybank.getMoney());
//		System.out.println("입금종료");
	}
	
}

class HongWife extends Thread{
	// 계좌 사용자
	// 출금
	@Override
	public void run() {
//		System.out.println("출금 전 잔액 : " + Thread04.mybank.getMoney());
//		System.out.println("홍길동와이프님 > 10000원 출금합니다.");
		Thread04.mybank.minusMoney(100000);
//		System.out.println("출금 후 잔액 : " + Thread04.mybank.getMoney());
//		System.out.println("출금종료");

	}
}

public class Thread04 {
	public static Bank mybank = new Bank();

	public static void main(String[] args) {
		// 공유영역 (임계영역 : critical section)
		/* 두 개 이상의 스레드가 동시에 접근할 수 있는 구역
		 * 동시에 여러개의 스레드가 하나의 값을 가지려고 하면
		 * 충돌이 발생할 수 있음.
		 * 교착상태 (deadlock)
		 * 한 순간에 하나의 스레드만 사용가능 : 세마포어(semaphore)
		 * 세마포어를 얻은 스레드만 접근 가능 / 나머지는 대기상태
		 * 
		 * 동기화(순서처리) : synchronized 키워드
		 * 동기화가 필요한 메서드 앞에 키워드로 선언
		 * 
		 * */
		System.out.println("main() -> ");
		System.out.println("현재잔액" + Thread04.mybank.getMoney());
		
		Hong hong = new Hong();
		HongWife wife = new HongWife();
		
		wife.start();
		hong.start();

	}

}

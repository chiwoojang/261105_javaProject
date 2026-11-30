package bank;

public class Customer {
	
	// 계좌주 + 계좌번호 -> 고유 Key
	// 멤버변수 : 계좌주, 계좌번호, 잔고
	/*
	 *  1. 입금 (내계좌입금)
 2. 출금 (내계좌출금)
 3. 송금 (타 계좌로 송금)
 4. 내 계좌 보기 (파일로 출력된 내용 읽어서 보기 -> 입출금 내용을 파일로 적고 해당 내용을 나중에 읽어서 보여줌)
 action : 금액 = 잔액
 

 
	 * */
	
	private Bank bank;
	private String name;
	private String account;
	private long balance;
	
	// 생성자
	public Customer(Bank bank, String name, String account, long balance) {
		super();
		this.bank = bank;
		this.name = name;
		this.account = account;
		this.balance = balance;
	}
		
	public Customer(Bank bank, String name, String account) {
		super();
		this.bank = bank;
		this.name = name;
		this.account = account;
	}

	public Customer() {
		super();
	}

	// 메서드
	// 계좌출력
	public String infoAccount() {
		return bank+":"+name+" "+account;
	}
	
	// 내가 내 계좌에 입금
	public void putMoney(long money) {
		
	}
	// 내가 내 계좌에서 출금
	public void drawMoney(long money) {
		
	}
	// 내가 타 계좌에 송금
	public void sendMoney(Customer customer,long money) {
		
	}
	
	// 타 계좌에서 내 계좌로 입금
	public void receiveMoney(Customer customer,long money) {
		
	}
	
	


	public Bank getBank() {
		return bank;
	}
	public void setBank(Bank bank) {
		this.bank = bank;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAccount() {
		return account;
	}
	public void setAccount(String account) {
		this.account = account;
	}
	public long getBalance() {
		return balance;
	}
	public void setBalance(long balance) {
		this.balance = balance;
	}
	@Override
	public String toString() {
		return "Customer [bank=" + bank + ", name=" + name + ", account=" + account + ", balance=" + balance + "]";
	}
	
	
	
	

}

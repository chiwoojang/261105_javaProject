package htsSimulator;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Customer {
	/*
	 *  4.2 Customer - 증권사명, ID, PWD, 고객명, 닉네임, 계좌번호 리스트, deposit(예수금) 
	 * */
	
	
	// 개인의 계좌정보
	// 은행명, 예금주, 계좌번호, 잔액
	private String securityName;
	private String customerId;
	private String CustomerPwd;
	private String name;
	private String nickName;
	private String accountNumber;
	private int deposit;
	private List<Position> positionList = new ArrayList<>();
	
	// 생성자
	public Customer() {
		super();
	}
	public Customer(String accountNumber) {
		super();
		this.accountNumber = accountNumber;
	}
	
	public Customer(String securityName, String accountNumber) {
		super();
		this.securityName = securityName;
		this.accountNumber = accountNumber;
	}
	
	
	public Customer(String securityName, String customerId, String name, String nickName,
			String accountNumber, int deposit) {
		super();
		this.securityName = securityName;
		this.customerId = customerId;
		this.CustomerPwd = "1111";
		this.name = name;
		this.nickName = nickName;
		this.accountNumber = accountNumber;
		this.deposit = deposit;
	}

	// 파일 설정
	public String getFileName() {
		return name+"_"+securityName+"_"+accountNumber+".txt";		
	}
	

	public void saveTranscation(String action,int amount) {
		// action : 입금,출금,송금 amount : 금액
		// 입금 : 1000원, 현재 잔액 = 51000원
		try {
			FileWriter fw = new FileWriter(getFileName(),true);
			fw.write(action+" : "+amount+"원, 현재 잔액 = "+deposit+"원 \n");
			fw.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	// 잔액 블러오기 (마지막 거래내역의 잔액)
	public void loadFromFile() {
		File file = new File(getFileName());
		if(!file.exists()) return;
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			String line = null;
			String lastLine = null;
			while((line=br.readLine())!=null) {
//				line = br.readLine();
//				if(line == null) {
//					break;
//				}
				lastLine = line;
			}
			
			if(lastLine!=null&&lastLine.contains("현재 잔액 = ")) {
				String[] parts = lastLine.split("현재 잔액 = ");
				deposit = Integer.parseInt(parts[1].replace("원", "").trim());
			}
			br.close();
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	
	public void deposit(int amount) {
		// TODO Auto-generated method stub
		deposit += amount;
		System.out.println(amount+"원 입급완료. 현재잔액 : " + deposit);
		saveTranscation("입금", amount);
		
	}
	
	public void withdraw(int amount) {
		// TODO Auto-generated method stub
		if(deposit >= amount) {
			deposit -= amount;
			System.out.println(amount+"원 출급완료. 현재잔액 : " + deposit);
			saveTranscation("출금", amount);
		}else {
			System.out.println("잔액부족! 출금 실패");
		}
	}
	
	public void transfer(Customer to,int amount) {
		if(deposit >= amount) {
			deposit -= amount;
			to.deposit += amount;
			
			System.out.println(to.name+"님께" +amount+"원 송금완료. 현재잔액 : " + deposit);
			saveTranscation("송금 -> "+to.name, amount); // 내 통장에서 적기
			to.saveTranscation("송금 <- "+name, amount); // 받는사람 통장에 적기
		}else {
			System.out.println("잔액부족! 송금 실패");
		}		
	}
		
	public void showAccountInfo() {
		// 내 통장 내역 가져오기
		System.out.println("은행명:"+securityName);
		System.out.println("계좌번호 : "+accountNumber+" / 이름 : "+name);
		System.out.println("-- 거래내역--");
		try {
			BufferedReader br = new BufferedReader(new FileReader(getFileName()));
			String line = null;
			while((line=br.readLine())!=null) {
				System.out.println(" - " + line);
			}
			br.close();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	
	public String getSecurityName() {
		return securityName;
	}
	public void setSecurityName(String bankName) {
		this.securityName = bankName;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getBalance() {
		return deposit;
	}
	public void setBalance(int balance) {
		this.deposit = balance;
	}


	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getCustomerPwd() {
		return CustomerPwd;
	}
	public void setCustomerPwd(String customerPwd) {
		CustomerPwd = customerPwd;
	}
	public String getNickName() {
		return nickName;
	}
	public void setNickName(String nickName) {
		this.nickName = nickName;
	}
	public int getDeposit() {
		return deposit;
	}
	public void setDeposit(int deposit) {
		this.deposit = deposit;
	}
	public List<Position> getPositionList() {
		return positionList;
	}
	public void setPositionList(List<Position> positionList) {
		this.positionList = positionList;
	}
	
	
	
	@Override
	public String toString() {
		return "Customer [securityName=" + securityName + ", customerId=" + customerId + ", CustomerPwd=" + CustomerPwd
				+ ", name=" + name + ", nickName=" + nickName + ", accountNumber=" + accountNumber + ", deposit="
				+ deposit + ", positionList=" + positionList + "]";
	}
	@Override
	public int hashCode() {
		return Objects.hash(accountNumber);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Customer other = (Customer) obj;
		return Objects.equals(accountNumber, other.accountNumber);
	}




	

}

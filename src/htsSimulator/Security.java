package htsSimulator;

import java.util.ArrayList;
import java.util.List;

public class Security {
	// 은행정보를 담고 있는 클래스
	// 은행마다 고객(계좌정보를 가지고 있음.
	// 은행명, 고객리스트
	private String securityName;
	private List<Customer> customers = new ArrayList<>();
	
	public Security(String bankName) {
		this.securityName = bankName;
	}
	
	public void addCustomer(Customer customer) {
		if(customer==null) return;
		if(customers.contains(new Customer(customer.getAccountNumber()))) {
			return;
		}
		customers.add(customer);
	}
	
	public Customer findCustomer(String accountNumber) {
		// 계좌번호를 받아서 고객 리스트에서 검색 후 고객객체 리턴
		int index = customers.indexOf(new Customer(accountNumber));	
		if(index==-1) {
			return null;
		}
		return customers.get(index);
	}

	public String getSecurityName() {
		return securityName;
	}

	public void setSecurityName(String bankName) {
		this.securityName = bankName;
	}

	public List<Customer> getCustomers() {
		return customers;
	}

	public void setCustomers(List<Customer> customers) {
		this.customers = customers;
	}

	@Override
	public String toString() {
		return "Bank [bankName=" + securityName + ", customers=" + customers + "]";
	}
	
	

}

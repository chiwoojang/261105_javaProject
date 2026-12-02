package htsSimulator;

import java.util.ArrayList;
import java.util.List;

public class SecurityList {
	private static final List<Security> securityList = new ArrayList<>(); // 전체계좌
	private static Customer mySecurity = new Customer();
	

	public SecurityList() {
		super();
	}
	
	
	public static Customer getMysecurity() {
		return mySecurity;
	}


	public static List<Security> getSecuritylist() {
		return securityList;
	}

	public static void addSecurity(Security security) {
        if (security != null) {
            securityList.add(security);
        }
    }
	
	public static void setMySecurity(Customer customer) {
		if(customer != null) {
			mySecurity = customer;
		}
	}
	
}

package bank;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		BankController bc = new BankController(scan);
		
	
		bc.run();

		
		scan.close();

	}

}

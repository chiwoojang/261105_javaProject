package htsSimulator;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class HtsMain {
	/*
	 * 3. 메뉴관리
 3.1 주식정보 - 개별주식정보, 종목리스트 , 테마정보, 관심종목  
 3.2 주식주문 - 주식주문, 체결내역보기, 미체결내역 보기, 주문수정, 주문삭제
 3.3 자산관리 - 계정관리, 잔고평가, 손익평가, 입출금
 3.4 로그아웃  
	 * */
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		HtsController hc = new HtsController(scan);
		
		// Hts 프로그램 실행
		hc.run();
		
		scan.close();

	}

}

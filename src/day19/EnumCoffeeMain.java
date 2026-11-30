package day19;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class EnumCoffeeMain {

	public static void main(String[] args) {
		// 커피 메뉴(가격)을 enum 클래스를 완성
		// 주문 클래스 커피에 대한 메뉴, 수량, 가격 => 출력 (Order Class)
		
		Scanner scan = new Scanner(System.in);
		List<Order> orderList = new ArrayList<Order>();
				
		// 메뉴 추가
		while(true) {
			System.out.println("1.아메리카노 2.라떼 3.모카 4.카푸치노 0.종료");
			
			try {				
				System.out.println("메뉴를 선택하세요>");
				int menu = scan.nextInt();
				
				if(menu==0) {
					System.out.println("---주문 종료---");
					break;
				}
				
				System.out.println("수량을 입력하세요.>");
				int cnt = scan.nextInt();
				if(cnt <= 0) {
					System.out.println("수량입력이 잘못되었습니다.");
					continue;
				}
				
				Coffee c = Coffee.values()[menu-1];
				orderList.add(new Order(c,cnt));
				
				
//				switch(menu) {
//				case 1 : orderList.add(new Order(Coffee.AMERICANO,cnt)); break;
//				case 2 : orderList.add(new Order(Coffee.LATTE,cnt));break;
//				case 3 : orderList.add(new Order(Coffee.MOCHA,cnt));break;
//				case 4 : orderList.add(new Order(Coffee.CAPPUCCINO,cnt));break;
//				default : System.out.println("메뉴가 없습니다.");break;
//				}
			} catch (Exception e) {
				System.out.println("메뉴선택이 잘못되었습니다.");
//				e.printStackTrace();
			}
			
			
		}
		
		// 메뉴 출력
//		orderList.stream().forEach(n-> System.out.println(n.getCoffee()+"\t"+n.getCoffee().getPrice()+"\t"+n.getCount()+"\t"+n.getTotalPrice()));
		orderList.stream().forEach(n-> System.out.println(n.toString()));
		
		// 총금액 출력
		System.out.println("--------------------------");
		int sum = orderList.stream().mapToInt(n-> n.getTotalPrice()).sum();
		System.out.println("총액   :   " + sum);
		
		
		
		scan.close();

	}

}

class Order{
	private Coffee coffee;
	private int count;
	
	// 생성자
	public Order(Coffee coffee, int count) {
		super();
		this.coffee = coffee;
		this.count = count;
	}
	public Order() {
		super();
	}	
	
	// method
	public int getTotalPrice() {
		return coffee.getPrice()*count;
	}
	
	
	public Coffee getCoffee() {
		return coffee;
	}
	public void setCoffee(Coffee coffee) {
		this.coffee = coffee;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	@Override
	public String toString() {
		return coffee + "*" + count + " => " + getTotalPrice();
	}
	
}

package htsSimulator;

import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


public class StockInfoController {
	
	// 서브 메뉴 컨트롤
	
	/*
	 *  4.8 StockInfoController
   - 주식종합정보를 보여 주는 메서드 집합
   - 메서드 : 종목정보보기, 시가총액순, 등락율상위, 거래량상위, 테마상위
	 * */
	
	private final Scanner scan;
	public StockInfoController(Scanner scan) {
		this.scan = scan;
	}
	
	public void run() {
//		System.out.println("주식정보관리 메뉴 컨트롤");
		
		while(true) {
			
			try {
				// 메뉴출력
				System.out.print("주식정보 : ");
				System.out.println("1.종목정보보기 | 2.시가총액순 |3.등락율상위 |4.거래량상위 |5.테마상위 |6.Exit ");
				System.out.println("------------------------------------------------------------------");
				System.out.print("메뉴입력 > ");
				
				// 메뉴입력
				int menu = scan.nextInt();
				// Exit처리
				if(menu==6) return;			
				// 메뉴처리
				switch(menu) {
				case 1: stockInfo(); break;
				case 2: filterMarketCap(); break;
				case 3: filterUpDownRate(); break;
				case 4: filterVolume(); break;
				case 5: filterTheme(); break;
				default : System.out.println("없는 메뉴입니다.");break;
				}
				
			} catch (Exception e) {
				System.out.println("메뉴입력이 잘못되었습니다.");;
				scan.nextLine();
			}
		}
	}

	public void filterTheme() {
		// TODO Auto-generated method stub
		ThemeList tl = new ThemeList();
		List<Theme> themeList = tl.getThemes();
		
		
		System.out.printf("%-15s %4s  %4s \n","테마명","종목수","등락율");
		System.out.println("--------------------------------------");		
		themeList.stream()
			.filter(n->n.themeUpdownRate() > -1)
			.sorted(new Comparator<Theme>() {

				@Override
				public int compare(Theme o1, Theme o2) {
					// TODO Auto-generated method stub
					return (int)(o2.themeUpdownRate()*10000)-(int)(o1.themeUpdownRate()*10000);
				}
				
			})
			.limit(10)
			.forEach(n-> System.out.printf("%-15s %3d 종목  %4.2f %%  \n",n.getThemeName(),
					n.getStockCodes().size(),n.themeUpdownRate()*100));		
		
	}		
		

	public void filterVolume() {
		// TODO Auto-generated method stub
		StockList sl = new StockList();
		List<Stock> stockList = sl.getStocks();
		
		System.out.printf("%-15s %10s  %4s %10s \n","종목명","현재가","등락율","거래량");
		System.out.println("--------------------------------------");		
		stockList.stream()
			.sorted(new Comparator<Stock>() {

				@Override
				public int compare(Stock o1, Stock o2) {
					// TODO Auto-generated method stub
					return (int)(o2.getStockPrice().getVolume())-(int)(o1.getStockPrice().getVolume());
				}
				
			})
			.limit(10)
			.forEach(n-> System.out.printf("%-15s %10d원  %4.2f %% %10d 주 \n",n.getStockName(),
					n.getStockPrice().getClose(),n.getStockPrice().updownRate()*100,n.getStockPrice().getVolume()));		
		
	}

	public void filterUpDownRate() {
		// TODO Auto-generated method stub
		StockList sl = new StockList();
		List<Stock> stockList = sl.getStocks();
		
		System.out.printf("%-15s %10s  %4s %10s \n","종목명","현재가","등락율","시가총액");
		System.out.println("--------------------------------------");		
		stockList.stream()
			.sorted(new Comparator<Stock>() {

				@Override
				public int compare(Stock o1, Stock o2) {
					// TODO Auto-generated method stub
					return (int)(o2.getStockPrice().updownRate()*10000)-(int)(o1.getStockPrice().updownRate()*10000);
				}
				
			})
			.limit(10)
			.forEach(n-> System.out.printf("%-15s %10d원  %4.2f %% %10d 천원 \n",n.getStockName(),
					n.getStockPrice().getClose(),n.getStockPrice().updownRate()*100,n.marketCap()));		
		
	}

	public void filterMarketCap() {
		// 시가총액으로 필터링
		StockList sl = new StockList();
		List<Stock> stockList = sl.getStocks();
		
		System.out.printf("%-15s %10s  %4s %10s \n","종목명","현재가","등락율","시가총액");
		System.out.println("--------------------------------------");		
		stockList.stream()
			.sorted(Comparator.comparing(Stock::marketCap,Comparator.reverseOrder()))
			.limit(10)
			.forEach(n-> System.out.printf("%-15s %10d원  %4.2f %10d 천원 \n",n.getStockName(),
					n.getStockPrice().getClose(),n.getStockPrice().updownRate()*100,n.marketCap()));
		
	}

	private void stockInfo() {
		// TODO Auto-generated method stub
		System.out.println("종목코드 입력 > ");
		String stockCode = scan.next();
		
		StockList sl = new StockList();
//		List<Stock> stocks = sl.getStocks();
//		int index = stocks.indexOf(new Stock(stockCode));
//		if(index!=-1) {
//			stocks.get(index).printStockInfoDetail();
//			return;
//		}
		Stock s=null;
		if((s = sl.isStockExit(stockCode))!=null) {
			s.printStockInfoDetail();
			return;
		}
		System.out.println("종목코드가 없습니다.");
		
	}

}

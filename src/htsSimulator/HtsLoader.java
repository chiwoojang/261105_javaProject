package htsSimulator;

import java.util.List;
import java.util.Scanner;

public class HtsLoader {
	
	public final Scanner scan;
	/*
	 *  4.8 HtsLoader
   - 메서드 : 주식가격 초기화, Customer 초기화
	 * */
	public HtsLoader(Scanner scan) {
		this.scan = scan;
	}
	
	
	public void load() {
		System.out.println("Hts 초기 로딩 프로세스 진행");
		// 주식현황 로드
		stockLoad();
		// 테마현황 로드
		themeLoad();
		// 증권사 로드
		securityLoad();
		// 고객현황 로드
//		customerLoad();
		
		// 내계좌 로드
		mySecurity();
		

	}
	
	

	public void stockLoad() {
		
		System.out.println("주식로딩");
		
		StockList sl = new StockList();
		sl.addStock(new Stock("s001","삼송전자",new Price(102000,103000),10000));
		sl.addStock(new Stock("s002","에스키닉스",new Price(5000,4950),18000));
		sl.addStock(new Stock("s003","우노스퀘어",new Price(15000,15100),5000));
		sl.addStock(new Stock("s004","손자바이오",new Price(54000,52000),20000));
		sl.addStock(new Stock("s005","기오",new Price(2500,2510),50000));
		sl.addStock(new Stock("s006","하노라스페이스",new Price(500000,490000),2000));
		sl.addStock(new Stock("s007","KS금융",new Price(32000,31000),5000));
		sl.addStock(new Stock("s008","키옹증권",new Price(1000,1000),10000));
		sl.addStock(new Stock("s009","혼도차",new Price(42000,40000),10000));
		sl.addStock(new Stock("s010","LQ일렉트릭",new Price(4600,4700),10000));
		sl.addStock(new Stock("s011","노바스틱스",new Price(12000,11500),10000));
		sl.addStock(new Stock("s012","화상중공업",new Price(25000,23000),10000));
		sl.addStock(new Stock("s013","동오조선",new Price(30000,33000),10000));
		sl.addStock(new Stock("s014","한라전력",new Price(10000,10500),10000));
		sl.addStock(new Stock("s015","홍아오션",new Price(60000,62000),10000));
		sl.addStock(new Stock("s016","카키온",new Price(19000,18000),10000));
		sl.addStock(new Stock("s017","삼산식품",new Price(3500,3600),10000));
		sl.addStock(new Stock("s018","에키파로",new Price(78000,80000),10000));
		sl.addStock(new Stock("s019","라나공업",new Price(87000,85000),10000));
		sl.addStock(new Stock("s020","원산IPU",new Price(900,900),10000));
		
		//volume, upRandomRate 를 임의로 지정
		for(Stock s : sl.getStocks()) {
			s.setUpRandomRate(((int)(Math.random()*50)+30)*0.01);  // 상승하락율 세팅
			s.getStockPrice().setVolume((int)(Math.random()*100000)+2000);
		}
		
		
	}
	
	public void themeLoad() {
		System.out.println("테마로딩");
		
		ThemeList tl = new ThemeList();
		tl.addTheme(new Theme("t001","AI",List.of("s001","s002")));
		tl.addTheme(new Theme("t002","방산",List.of("s011","s018","s004")));
		tl.addTheme(new Theme("t003","신재생에너지",List.of("s004","s007","s010","s013")));
		tl.addTheme(new Theme("t004","원유",List.of("s003","s012")));
		tl.addTheme(new Theme("t005","신약",List.of("s007","s012","s019")));
		tl.addTheme(new Theme("t006","물가상승",List.of("s013","s006")));	
		
//		System.out.println(tl.getThemes().get(0));
		
		setInitialTheme();
		
//		StockList sl = new StockList();
//		sl.getStocks().get(0).printStockInfoDetail();
	}
	
	// 주식에 테마를 초기부여함
	public void setInitialTheme() {
		
		System.out.println("주식초기테마 배정");
		ThemeList tl = new ThemeList();
		StockList sl = new StockList();
		List<Theme> tmpThemes = tl.getThemes();
//		System.out.println(tmpThemes.get(0));
		List<Stock> stocks = sl.getStocks();
		for(Theme t : tmpThemes ) {
//			System.out.println(t.getThemeCode());
			if(t.getStockCodes()!=null) {				
				for(String strCode : t.getStockCodes()) {
					Stock stock = null;
					if((stock=sl.isStockExit(strCode))!=null) {
						stock.getThemeCodes().add(t.getThemeCode());
					}
				}
			}

		}
	}
	
	public void securityLoad() {
		System.out.println("증권사 로딩");
		SecurityList sec = new SecurityList();
		sec.getSecuritylist().add(new Security("키움증권"));
		sec.getSecuritylist().add(new Security("미래에셋증권"));
		
//		securityList.get(0).addCustomer(new Customer("키움증권","kw001","홍길동","홍나비","1001",50000000));
		
		Security c = sec.getSecuritylist().get(0);
		c.addCustomer(new Customer("키움증권","kw001","홍길동","홍나비","1001",50000000));
		c.addCustomer(new Customer("키움증권","kw002","김미선","김매미","1002",200000));
		c.addCustomer(new Customer("키움증권","kw003","이순신","이개미","1003",100000));
		Security c2 = sec.getSecuritylist().get(1);
		c2.addCustomer(new Customer("미래에셋증권","ma001","홍길동","홍참새","2001",50000));
		c2.addCustomer(new Customer("미래에셋증권","ma002","김미선","김황새","2002",100000));
		c2.addCustomer(new Customer("미레에셋증권","ma003","짱구","짱제비","2003",60000));		
				
	}
	
	public void mySecurity() {
		// TODO Auto-generated method stub
		SecurityList sec = new SecurityList();
		System.out.println("-- 내 계좌 설정 --");
//		System.out.println("은행 > (1.우리은행 2.신한은행)");
//		int num = scan.nextInt();
//		if(num <1 || num >2) {
//			System.out.println("은행선택 오류!!");
//			return;
//		}
//		String bank = num==1?"우리은행":"신한은행";
//		System.out.println("계좌번호 > ");
//		String account = scan.next();
		
		Customer c = searchAccount(scan);
		if(c==null) {
			System.out.println("해당 계좌가 존재하지 않습니다.");
			return;
		}
		sec.setMySecurity(c);
//		mySecurity = c;
		System.out.println(sec.getMysecurity().toString());
	}
	
	public Customer searchAccount(Scanner scan) {
		SecurityList sec = new SecurityList();
		// 계좌 찾기
		System.out.println("증권사 > (1.키움증권 2.미래에셋증권)");
		int num = scan.nextInt();
		if(num <1 || num >2) {
			System.out.println("증권사 선택 오류!!");
			return null;
		}
		String security = num==1?"키움증권":"미래에셋증권";
		System.out.println("계좌번호 > ");
		String account = scan.next();
		
		Customer c = sec.getSecuritylist().get(num-1).findCustomer(account);
		return c;
//		if(c==null) {
//			System.out.println("해당 계좌가 존재하지 않습니다.");
//			return;
//		}		
	}	
}

package htsSimulator;

public class Price {
	/*
	 *  4.3 Price
   - 전일종가, 시초가, 현재가, 고가, 저가, 거래량
	 * */
	private final double LIMIT_RATE=0.3;
	private int ytClose;
	private int open;
	private int close;
	private int low;
	private int high;
	private int volume;
	
	
	// 생성자
	public Price() {
		super();
	}


	public Price(int open, int close, int low, int high) {
		super();
		this.open = open;
		this.close = close;
		this.low = low;
		this.high = high;
	}
	
	public Price(int ytClose, int open, int close, int low, int high) {
		super();
		this.ytClose = ytClose;
		this.open = open;
		this.close = close;
		this.low = low;
		this.high = high;
	}
	
	public Price(int ytClose, int open) {
		super();
		this.ytClose = ytClose;
		this.open = open;
		this.close = open;
		this.low = open;
		this.high = open;
	}
	
	public Price(int ytClose, int open, int close, int low, int high, int volume) {
		super();
		this.ytClose = ytClose;
		this.open = open;
		this.close = close;
		this.low = low;
		this.high = high;
		this.volume = volume;
	}
	
	// 메서드
	// 등락율 리턴
	public double updownRate() {
		return ((double)close/ytClose)-1;
	}
	
	// 등락값
	public int updownPrice() {
		return close-ytClose;
	}
	
	// 거래량 증가
	public void addVolume(int volume) {
		if(volume<0) {
			return;
		}
		this.volume += volume;
	}
	
	// 틱가격 리턴
	public int tickPrice(int price) {
		int tick=price<2000?1
				:price<5000?5
				:price<20000?10
				:price<50000?50
				:price<200000?100
				:price<500000?500
				:1000;
		return tick;
	}
	
	// 상하한가 체크
	public boolean isOverLimitPrice(int price) {
		double upLimit = ytClose*(1+LIMIT_RATE);
		double downLimit = ytClose*(1-LIMIT_RATE);
		
		return (price < downLimit || price > upLimit);
		
	}
	
	// 가격 1틱 증가 - 증감 후 고저점 갱신 처리
	public void priceUp() {
		int upPrice = close + tickPrice(close);
		if(!(isOverLimitPrice(upPrice))) {
			close = upPrice;
			checkHigh(close);
		}
		
	}
	
	public void priceUp(int nTick) {
		int upPrice = close + tickPrice(close)*nTick;
		if(!(isOverLimitPrice(upPrice))) {
			close = upPrice;
			checkHigh(close);
		}
		
	}	
	
	public void priceDown() {
		int downPrice = close - tickPrice(close);
		if(!(isOverLimitPrice(downPrice))) {
			close = downPrice;		
			checkLow(close);
		}
	}
	
	public void priceDown(int nTick) {
		int downPrice = close - tickPrice(close)*nTick;
		if(!(isOverLimitPrice(downPrice))) {
			close = downPrice;		
			checkLow(close);
		}
	}	
	
	
	
	// 고점 갱신
	public boolean checkHigh(int price) {
		if(price > this.high) {
			if(!isOverLimitPrice(price)) this.high = price;
			return true;
		}else {
			return false;
		}
	}
	
	// 저점 갱신
	public boolean checkLow(int price) {
		if(price < this.low) {
			if(!(isOverLimitPrice(price))) this.low = price;
			return true;
		}else {
			return false;
		}
	}
	
	

	// getter, setter
	public int getYtClose() {
		return ytClose;
	}


	public void setYtClose(int ytClose) {
		this.ytClose = ytClose;
	}


	public int getOpen() {
		return open;
	}


	public void setOpen(int open) {
		this.open = open;
	}


	public int getClose() {
		return close;
	}


	public void setClose(int close) {
		this.close = close;
	}


	public int getLow() {
		return low;
	}


	public void setLow(int low) {
		this.low = low;
	}


	public int getHigh() {
		return high;
	}


	public void setHigh(int high) {
		this.high = high;
	}


	public int getVolume() {
		return volume;
	}


	public void setVolume(int volume) {
		this.volume = volume;
	}


	@Override
	public String toString() {
		return "Price [ytClose=" + ytClose + ", open=" + open + ", close=" + close + ", low=" + low + ", high=" + high
				+ ", volume=" + volume + "]";
	}
	
	
	

	
	
	
}

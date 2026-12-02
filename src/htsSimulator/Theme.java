package htsSimulator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Theme {
	/*
	 *  4.5 Theme
   - 테마코드, 테마이름, 테마개요, 종목코드 리스트, List<Taling>
	 * */
	
	private String themeCode;
	private String themeName;
	private String themeIntro;
	private List<String> stockCodes = new ArrayList<>();
	private List<Talking> talking = new ArrayList<>();
	
	// 생성자
	public Theme() {
		super();
	}
	
	public Theme(String themeCode) {
		super();
		this.themeCode = themeCode;
	}	

	public Theme(String themeCode, String themeName) {
		super();
		this.themeCode = themeCode;
		this.themeName = themeName;
	}

	public Theme(String themeCode, String themeName, String themeIntro) {
		super();
		this.themeCode = themeCode;
		this.themeName = themeName;
		this.themeIntro = themeIntro;
	}
	
	

	public Theme(String themeCode, String themeName, List<String> stockCodes) {
		super();
		this.themeCode = themeCode;
		this.themeName = themeName;
		this.stockCodes = stockCodes;
	}

	public Theme(String themeCode, String themeName, String themeIntro, List<String> stockCodes) {
		super();
		this.themeCode = themeCode;
		this.themeName = themeName;
		this.themeIntro = themeIntro;
		this.stockCodes = stockCodes;
	}
	
	// 메서드
	public double themeUpdownRate() {
		if(stockCodes==null) {
			return -1;			
		}
		double sum = 0;
		int cnt = 0;
		StockList sl = new StockList();
		Stock stock = null;
		for(String sCode : stockCodes) {
			if((stock = sl.isStockExit(sCode))!=null) {
				sum += stock.getStockPrice().updownRate();
				cnt += 1;
			}
		}
		
		return sum/cnt;
		
	}
	
	
	// getter, setter

	public String getThemeCode() {
		return themeCode;
	}

	public void setThemeCode(String themeCode) {
		this.themeCode = themeCode;
	}

	public String getThemeName() {
		return themeName;
	}

	public void setThemeName(String themeName) {
		this.themeName = themeName;
	}

	public String getThemeIntro() {
		return themeIntro;
	}

	public void setThemeIntro(String themeIntro) {
		this.themeIntro = themeIntro;
	}

	public List<String> getStockCodes() {
		return stockCodes;
	}

	public void setStockCodes(List<String> stockCodes) {
		this.stockCodes = stockCodes;
	}

	public List<Talking> getTalking() {
		return talking;
	}

	public void setTalking(List<Talking> talking) {
		this.talking = talking;
	}

	@Override
	public String toString() {
		return "Theme [themeCode=" + themeCode + ", themeName=" + themeName + ", themeIntro=" + themeIntro
				+ ", stockCodes=" + stockCodes + ", talking=" + talking + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(themeCode);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Theme other = (Theme) obj;
		return Objects.equals(themeCode, other.themeCode);
	}
	

	
	
}

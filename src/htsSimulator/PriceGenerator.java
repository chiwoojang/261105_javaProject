package htsSimulator;

import java.util.List;

public class PriceGenerator extends Thread {
	
	private StockList stocklist = new StockList();
//	private Stock stock;
	private boolean isStop=false;
	
	public boolean getIsStop() {
		return isStop;
	}

	public void setIsStop(boolean isStop) {
		this.isStop = isStop;
	}

	@Override
	public void run() {
		List<Stock> sl = stocklist.getStocks();
		// TODO Auto-generated method stub
		while(true) {
			
			if(isStop) {
				break;
			}
			
			int choice = (int)(Math.random()*sl.size());
			Stock stock = sl.get(choice);
			double d = Math.random();
			String upOrDown = (d<stock.getUpRandomRate()?"up":"down");
			if(upOrDown.equals("up")) {
				stock.getStockPrice().priceUp();
				int vol = (int)(Math.random()*30) + 1;
				stock.getStockPrice().addVolume(vol);
			}else {
				stock.getStockPrice().priceDown();
				int vol = (int)(Math.random()*30) + 1;
				stock.getStockPrice().addVolume(vol);				
			}
			
//			System.out.println(stock.getStockName()+ ":"+stock.getStockPrice() + "  " + upOrDown);
			
			try {
				sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
	}

}

package Day11and12PracticeProblems;

import java.util.ArrayList;

public class StockPortfolio {
	private ArrayList<Stock> stocks=new ArrayList();
	
	public void addStock(Stock stock) {
		stocks.add(stock);
	}
	public void printReport()
	{
		double totalValue=0;
		
		for(Stock stock:stocks )
		{
			double value = stock.getStockValue();
			totalValue+=value;
			System.out.println(stock.getName() + " Value : " + value);
		}
		 System.out.println("Total Stock Value: " + totalValue);
	}

}

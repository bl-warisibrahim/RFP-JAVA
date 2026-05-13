package Day11and12PracticeProblems;

public class Stock {
	private String name;
	private int numberOfShares;
	private double sharePrice;
	
	public Stock(String name, int numberOfShares, double sharePrice) {
        this.name = name;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
    }
	 public double getStockValue() {
	        return numberOfShares * sharePrice;
	    }
	
	 public String getName() {
	        return name;
	    }

}

package Day11and12PracticeProblems;

import java.util.ArrayList;

public class StockAccount {
	private ArrayList<CompanyShares> companyShares = new ArrayList<>();

    public void buy(String symbol, int shares) {
        for (CompanyShares cs : companyShares) {
            if (cs.getSymbol().equals(symbol)) {
                cs.setShares(cs.getShares() + shares);
                return;
            }
        }
        companyShares.add(new CompanyShares(symbol, shares));
    }
    public void sell(String symbol, int shares) {
        for (CompanyShares cs : companyShares) {
            if (cs.getSymbol().equals(symbol) && cs.getShares() >= shares) {
                cs.setShares(cs.getShares() - shares);
                return;
            }
        }
        System.out.println("Not enough shares to sell");
    }


}

package CompanySpecific.CapitalOne.q1;

public class BestTimeToBuyAndSellStocks {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int buy = prices[0];
        for(int sell=1; sell<prices.length; sell++){
            if(prices[sell] < buy)
                buy = prices[sell];
            else
                maxProfit = Math.max(maxProfit, prices[sell] - buy);
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        BestTimeToBuyAndSellStocks bestTimeToBuyAndSellStocks = new BestTimeToBuyAndSellStocks();
        System.out.println(bestTimeToBuyAndSellStocks.maxProfit(new int[]{7,1,5,3,6,4}));
    }
}

class Solution {
    public int maxProfit(int[] prices) {
        int price = prices[0];
        int profit = Integer.MIN_VALUE;
        for(int i = 0 ; i < prices.length ; i++) {
          
                price = Math.min(prices[i],price);
                profit = Math.max(prices[i]-price,profit);
            
        }
        return profit;
    }
}
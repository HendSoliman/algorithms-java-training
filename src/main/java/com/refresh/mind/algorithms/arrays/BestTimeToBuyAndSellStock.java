package com.refresh.mind.algorithms.arrays;

public class BestTimeToBuyAndSellStock {
    public static int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) return 0;
        
        //7,6,4,3,1
        int n = prices.length;    // 5
        
        int minPrice = prices[0];
        int maxProfit = 0;
        
        for (int i = 1; i < n; i++) {
            
            // What the min price ?
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
            
            //    what the max Profit ?
            int todaysProfit = prices[i] - minPrice;
            maxProfit = Math.max(maxProfit, todaysProfit);
        }
        
        return maxProfit;
        
    }
}
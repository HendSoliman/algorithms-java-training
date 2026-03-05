package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BestTimeToBuyAndSellStockTest {
    
    @Test
    void shouldReturnZeroForAnEmptyArray() {
        
        int[] prices = {};
        assertEquals(0, BestTimeToBuyAndSellStock.maxProfit(prices));
    }
    
    @Test
    void shouldReturn_2() {


//        Explanation: In this case, no transactions are done and the max profit = 0.
        int[] prices = {2, 4, 1};
        assertEquals(2, BestTimeToBuyAndSellStock.maxProfit(prices));
    }
    @Test
    void shouldReturn_5() {
//        Explanation: In this case, no transactions are done and the max profit = 0.
        int[] prices = {7, 1, 5, 3, 6, 4};
        assertEquals(5, BestTimeToBuyAndSellStock.maxProfit(prices));
    }
    
}
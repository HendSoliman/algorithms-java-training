package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ContainerWithMostWaterTest {
    
    
    @Test
    void testcMaxArea() {
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        
        int result = ContainerWithMostWater.maxArea(height);
        assertEquals(49, result);
        
    }
    
    @Test
    void testcMaxArea_2() {
        int[] height = {1, 1};
        
        int result = ContainerWithMostWater.maxArea(height);
        assertEquals(1, result);
        
    }
    
    
}
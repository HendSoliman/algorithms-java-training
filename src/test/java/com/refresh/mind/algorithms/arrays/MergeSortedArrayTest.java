package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MergeSortedArrayTest {
    
    @Test
    void mergeSortedArray() {
//        int [] num1,int [] num2
        int[] num1 = {1, 2, 3,0,0,0};
        int[] num2 = {2, 5, 6};
        
        
        MergeSortedArray.merge(num1, num2, 3, 3);
        int[] expected = {1, 2, 2, 3, 5, 6};
//        assertEquals(6, result.length);
        assertArrayEquals(expected, num1);
        
        
    }
    @Test
    void mergeSortedArray2() {
//        int [] num1,int [] num2
        int[] num1 = {0};
        int[] num2 = {1};
        
        
        MergeSortedArray.merge(num1, num2, 0, 1);
        int[] expected = {1};
//        assertEquals(6, result.length);
        assertArrayEquals(expected, num1);
        
        
    }
    
}
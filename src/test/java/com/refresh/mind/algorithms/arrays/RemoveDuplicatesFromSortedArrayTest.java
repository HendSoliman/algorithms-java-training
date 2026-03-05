package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RemoveDuplicatesFromSortedArrayTest {
    
    
    @Test
    void test() {
        
        int[] nums = {0, 0, 1, 1, 1, 1, 2, 3, 3};
//        Output: 7, nums = [0,0,1,1,2,3,3,_,_]
        assertEquals(7, RemoveDuplicatesFromSortedArray.removeDuplicatesFromSortedArray(nums));
    }
    
}
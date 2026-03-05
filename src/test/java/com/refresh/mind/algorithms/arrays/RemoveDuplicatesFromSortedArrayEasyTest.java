package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RemoveDuplicatesFromSortedArrayEasyTest {
    
    
    @Test
    void test() {
        
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
//        Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
        assertEquals(5, RemoveDuplicatesFromSortedArrayEasy.removeDuplicatesFromSortedArray(nums));
    }
    
}
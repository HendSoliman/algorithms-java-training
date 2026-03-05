package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MajorityElementTest {
    
    
    @Test
    void findMaj() {
        
        int[] nums = {3, 2, 3,5,5,5,5};
        assertEquals(5, MajorityElement.majorityElement(nums));
        
        
        int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
        assertEquals(2, MajorityElement.majorityElement(nums2));
        
        
    }
    
}
package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ThreeSumTest {
    
    @Test
    void testThreeSum() {
        
        int[] nums = {-1, 0, 1, 2, -1, -4};
        List<List<Integer>> result = ThreeSum.threeSum(nums);
//        [[-1,-1,2],[-1,0,1]]);
        List<Integer> list1 = List.of(-1, -1, 2);
        List<Integer> list2 = List.of(-1, 0, 1);
        List<List<Integer>> expecteOupt = List.of(list1, list2);
        assertEquals(expecteOupt, result);
    }
    
    
//    [-100,-70,-60,110,120,130,160]
    
    @Test
    void testThreeSum2() {
        
        int[] nums = {-100,-70,-60,110,120,130,160};
        List<List<Integer>> result = ThreeSum.threeSum(nums);
//        [[-1,-1,2],[-1,0,1]]);
        List<Integer> list1 = List.of(-100,-60,160);
        List<Integer> list2 = List.of(-70,-60,130);
        List<List<Integer>> expecteOupt = List.of(list1, list2);
        assertEquals(expecteOupt, result);
    }
    
}
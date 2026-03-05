package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class RotateArrayTest {
    
    @Test
    void rotateAnEmptyArray() {
//        Input: nums = [1,2,3,4,5,6,7], k = 3
//        Output: [5,6,7,1,2,3,4]
        int[] nums = new int[0];
        int k = 3;
        assertThrows(IllegalArgumentException.class, () -> RotateArray.rotate(nums, k));
        
        
    }
    
    @Test
    void rotateArray() {
//        Input: nums = [1,2,3,4,5,6,7], k = 3
//        Output: [5,6,7,1,2,3,4]
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;
        int[] expectedArray = {5, 6, 7, 1, 2, 3, 4};
        RotateArray.rotate(nums, k);
        assertArrayEquals(expectedArray, nums);
        
        
    }
    
}
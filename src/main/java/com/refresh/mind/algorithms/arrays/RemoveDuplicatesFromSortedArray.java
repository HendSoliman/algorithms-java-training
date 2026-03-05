package com.refresh.mind.algorithms.arrays;

public class RemoveDuplicatesFromSortedArray {
    public static int removeDuplicatesFromSortedArray(int[] nums) {

        int k = 2;
        for (int i = 2; i < nums.length; i++) {
            
            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }
        
        return k;
    }
}

    


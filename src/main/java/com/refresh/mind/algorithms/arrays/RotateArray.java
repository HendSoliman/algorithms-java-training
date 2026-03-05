package com.refresh.mind.algorithms.arrays;

public class RotateArray {
    //    Input: nums = [1,2,3,4,5,6,7], k = 3
    //     Output:       [5,6,7,1,2,3,4]
    public static void rotate(int[] nums, int k) {
        if (nums.length == 0) return;
        int n = nums.length;
        k = k % n;
        
        int[] rotatedArray = new int[nums.length];
        
        for (int i = 0; i < n; i++) {
            rotatedArray[(i + k) % n] = nums[i];
        }
        System.arraycopy(rotatedArray, 0, nums, 0, n);
       
    }
    
    
}

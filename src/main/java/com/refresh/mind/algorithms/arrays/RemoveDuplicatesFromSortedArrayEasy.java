package com.refresh.mind.algorithms.arrays;

public class RemoveDuplicatesFromSortedArrayEasy {
    public static int removeDuplicatesFromSortedArray(int[] nums) {

//        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
////        Output: 5, nums = [0,1,2,3,4,_,_,_,_,_]
        int k = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[k - 1]) {
                nums[k] = nums[i];
                k++;
            }
            
        }
        return k;
    }
}

    


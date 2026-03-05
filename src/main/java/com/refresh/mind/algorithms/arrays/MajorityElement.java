package com.refresh.mind.algorithms.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    
    public static int majorityElementUsingMap(int[] nums) {

//        int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
        // I will use Map first
        if (nums.length == 0) return 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int max = 0;
        int result = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                result = entry.getKey();
            }
        }
        return result;
    }
    
    
    public static int majorityElement(int[] nums) {

//        int[] nums2 = {2, 2, 1, 1, 1, 2, 2};
//        int[] nums2 = {1, 1, 1, 2, 2,2, 2};
        // I will use Map first
        if (nums.length == 0) return 0;
        Arrays.sort(nums);
        return nums[nums.length / 2];
       
       
    }
}

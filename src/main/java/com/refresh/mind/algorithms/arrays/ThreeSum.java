package com.refresh.mind.algorithms.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum {
    
    //    {-1, 0, 1, 2, -1, -4};
//    bacome
//    { -4,-1,-1,  0, 1, 2};
    public static List<List<Integer>> threeSum(int[] nums) {
        int[] sortedArray = Arrays.stream(nums).sorted().toArray();
        List<List<Integer>> result = new ArrayList<>();
        
        for (int i = 0; i < sortedArray.length - 2; i++) {
            if (i > 0 && sortedArray[i] == sortedArray[i - 1]) continue;//Second iteration:i = 1 → -1   same value
            
            int L = i + 1;
            int R = sortedArray.length - 1;
            while (L < R) {
                int check3Sum = sortedArray[i] + sortedArray[L] + sortedArray[R];
                
                if (check3Sum == 0) {
                    result.add(List.of(sortedArray[i], sortedArray[L], sortedArray[R]));
                    L++;
                    R--;
                } else if (check3Sum < 0) {
//                then move to Right
                    L++;
                    
                }
                else {
//                then move to Right
                    R--;
                    
                }
            }
            
        }
        return result;
    }
}

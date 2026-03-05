package com.refresh.mind.algorithms.arrays;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RemoveElement {
    public static int removeElement(int[] nums, int val) {

//        int [] nums2 = {0,1,2,2,3,0,4,2} ;
//        int [] nums2 = {0,1,2,2,3,0,4,2} ;


//        int [] expectedNum2 = {0,1,3,0,4,2,2,2};
        
        int counter = 0;
        int j = nums.length - 1;
        for (int i = 0; i <= nums.length - 1; i++) {
            while (i <= j) {
                if (nums[i] != val) {
                    i++;
                    counter++;
                } else {
                    int tempSwap = nums[j];  //5
                    nums[j] = nums[i]; //2
                    nums[i] = tempSwap;
                    j--;
                }
            }
        }
        return counter;
    }
    
    public static CompletableFuture<Integer> removeElemntAsyn(int[] nums, int val) {
        int validThreadPool = Runtime.getRuntime().availableProcessors();
        ExecutorService executorService = Executors.newFixedThreadPool(validThreadPool);
        return CompletableFuture.supplyAsync(() ->
                
                removeElement(nums, val), executorService
        
        );
        
    }
    
}

package com.refresh.mind.algorithms.arrays;

public class MergeSortedArray {
    
    
    public static void merge(int[] num1, int[] num2, int m, int n) {
//        int[] num1 = {1, 2, 3,0,0,0};
//        int[] num2 = {2, 5, 6};
        
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;
        // place the value in the right posistion
        while (i >= 0 && j >= 0) {
            if (num2[j] > num1[i]) num1[k--] = num2[j--];
            else if (num2[j] < num1[i]) num1[k--] = num1[i--];
            else num1[k--] = num1[i--];
        }
        // If nums2 still has elements, copy them
        while (j >= 0) {
            num1[k] = num2[j];
            j--;
            k--;
        }
        
    }
}

package com.refresh.mind.algorithms.arrays;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class ContainerWithMostWater {
    
    public static int maxArea(int[] height) {
        int L = 0;
        int R = height.length - 1;
        int maxHeight = 0;
        
        while (L < R) {
            int area = min(height[R], height[L]) * (R - L);
            maxHeight = max(maxHeight, area);
            if (height[L] < height[R])
                L++;
            else
                R--;
        }
        return maxHeight;
    }
}

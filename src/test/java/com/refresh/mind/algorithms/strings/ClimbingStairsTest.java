package com.refresh.mind.algorithms.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClimbingStairsTest {
    
    
    @Test
    void shouldGetStepsToReachTop() {
        int input = 3;
        assertEquals(3, ClimbingStairs.climbStairs(input));
    }
    
    @Test
    void shouldGetStepsToReachTop2() {
        int input = 37;
        assertEquals(39088169, ClimbingStairs.climbStairs(input));
    }
    @Test
    void shouldGetStepsToReachTop_5() {
        int input = 5;
        assertEquals(5, ClimbingStairs.climbStairs(input));
    }
    
}
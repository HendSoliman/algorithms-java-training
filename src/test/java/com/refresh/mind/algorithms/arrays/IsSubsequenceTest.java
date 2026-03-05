package com.refresh.mind.algorithms.arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class IsSubsequenceTest {
    
    
    @Test
    void test() {
//        Input: s = "abc", t = "ahbgdc"
        String input = "abc";
        String second = "ahbgdc";
        
        assertEquals(true, IsSubsequence.isSubsequence(input, second));
    }
 
    @Test
    void test2() {
//        Input: s = "abc", t = "ahbgdc"
        String input = "axc";
        String second = "ahbgdc";
        
        assertEquals(false, IsSubsequence.isSubsequence(input, second));
    }
}
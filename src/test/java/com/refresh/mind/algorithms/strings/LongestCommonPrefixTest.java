package com.refresh.mind.algorithms.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LongestCommonPrefixTest {
    
    
    @Test
    void invalidInput() {
        String[] strs = new String[0];
        
        assertEquals("", LongestCommonPrefix.longestCommonPrefix(strs));
        
    }
    
    @Test
    void validPrefixShouldBeReturn() {
        String[] strs = {"flower", "flow", "flight"};
        assertEquals("fl", LongestCommonPrefix.longestCommonPrefix(strs));
    }
    
}
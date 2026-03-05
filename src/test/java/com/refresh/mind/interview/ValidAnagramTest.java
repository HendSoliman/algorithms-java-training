package com.refresh.mind.interview;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValidAnagramTest {
    
    
    
    @Test
    public void isAnagram() {
        ValidAnagram validAnagram = new ValidAnagram();
        assertTrue(validAnagram.isAnagram("rac", "car"));
        assertFalse(validAnagram.isAnagram("rat", "car"));
        
    }
}
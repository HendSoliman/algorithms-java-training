package com.refresh.mind.algorithms.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ValidPalindromeTest {
    
    
    @Test
    void testIsValid() {
        
        
        String s = "A man, a plan, a canal: Panama";
        boolean result = ValidPalindrome.isPalindrome(s);

        assertEquals(true, result);


        String s2 = "race a car";
        boolean result2 = ValidPalindrome.isPalindrome(s2);

        assertEquals(false, result2);

        String s3 = " ";
        boolean result3 = ValidPalindrome.isPalindrome(s3);

        assertEquals(true, result3);
        
    }
    
}
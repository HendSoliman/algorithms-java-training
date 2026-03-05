package com.refresh.mind.algorithms.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidParenthesesTest {
    
    
    @Test
    void shouldBeFalse() {
        String s = "";
        
        assertFalse(ValidParentheses.isValid(s));
    }
    @Test
    void non_balance_should_be_false() {
        String s = "()(]";
        
        assertFalse(ValidParentheses.isValid(s));
    }
    
    @Test
    void shouldBeVali() {
        String s = "()[]{}";
        
        assertTrue(ValidParentheses.isValid(s));
    }
    
}
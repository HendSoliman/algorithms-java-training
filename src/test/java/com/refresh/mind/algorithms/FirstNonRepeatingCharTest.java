package com.refresh.mind.algorithms;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FirstNonRepeatingCharTest {
    
    
    
    @Test
    void firstNonRepeatingChar() {
        // Arrange
        String input = "swiss" ;
        
        // Act
        char result = FirstNonRepeatingChar.findFirstNonRepeatingChar(input);
        
        // Assert
        
        assertEquals('w', result);
        
        
    }
    
}
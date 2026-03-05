package com.refresh.mind.algorithms.strings;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RomanToIntegerTest {

     @Test
    void shouldReturnNegative(){
        String value1="";
        String value2=null;
        
        assertEquals(-1,RomanToInteger.romanToInt(value1));
        assertEquals(-1, RomanToInteger.romanToInt(value2));
        
    }
    @Test
    void shouldSumNormalOrder(){
  
        String value1="III";
        String value2="LVIII";
        String value3="MCMXCIV";
      
        assertEquals(3,RomanToInteger.romanToInt(value1));
        assertEquals(58, RomanToInteger.romanToInt(value2));
        assertEquals(1994, RomanToInteger.romanToInt(value3));
        
    }
    
}
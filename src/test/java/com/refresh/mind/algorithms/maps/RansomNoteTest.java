package com.refresh.mind.algorithms.maps;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RansomNoteTest {
    
    
    @Test
    void shouldReturnTrue() {

//        Input: ransomNote = "aa", magazine = "aab"
//        Output: true
        String ransomNote = "aa";
        String magazine = "aab";
        assertTrue(RansomNote.canConstruct(ransomNote, magazine));
        
    }
    
    @Test
    void shouldReturnFalse() {

//        Input: ransomNote = "aa", magazine = "ab"
//        Output: false
        String ransomNote = "aa";
        String magazine = "ab";
        assertFalse(RansomNote.canConstruct(ransomNote, magazine));
        
    }
}
package com.refresh.mind.algorithms.maps;

import java.util.HashMap;
import java.util.Map;

public class RansomNote {
    
    
    public static boolean canConstruct(String ransomNote, String magazine) {
        // Optimization: if note is longer than magazine, it's impossible
        if (ransomNote.length() > magazine.length()) return false;
        
        Map<Character, Integer> charCount = new HashMap<>();
        
        // 1. Build the frequency map from the magazine
        for (char letter : magazine.toCharArray()) {
            charCount.put(letter, charCount.getOrDefault(letter, 0) + 1);
        }
        
        // 2. Iterate through the ransomNote
        for (int i = 0; i < ransomNote.length(); i++) {
            char c = ransomNote.charAt(i);
            
            // Check if we have the letter and if we have enough of them
            int count = charCount.getOrDefault(c, 0);
            
            if (count == 0) {
                return false; // Not enough letters!
            }
            
            // Update the map (decrement the count)
            charCount.put(c, count - 1);
        }
        
        
        return true;
    }
}
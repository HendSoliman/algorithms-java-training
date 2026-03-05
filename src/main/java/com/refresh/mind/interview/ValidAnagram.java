package com.refresh.mind.interview;

import java.util.stream.Collectors;

public class ValidAnagram {
    
    
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
//       return usingArray(s, t);
        
        return usingDeclartiveProgramming(s,t);
       
        
    }
    
    private boolean usingDeclartiveProgramming(String s, String t) {
        
        return s.chars().sorted().boxed().toList()
                .equals(t.chars().sorted().boxed().toList());
    
        
    }
    
    private boolean usingArray(String s, String t) {
        int[] countChars = new int[256];
        for (int i = 0; i < s.length(); i++) {
            countChars[s.charAt(i)]++;
        }
        for (int i = 0; i < t.length(); i++) {
            countChars[t.charAt(i)]--;
            // If any count goes below 0, it's not an anagram
            if (countChars[t.charAt(i)] < 0) return false;
        }
        // if sum is 0 then they are anagram
        // count sum of countChars
        int count = 0;
        for (int countChar : countChars) {
            count += countChar;
        }
        return count == 0;
        
    }
    
}

package com.refresh.mind.algorithms.strings;

import java.util.Map;

public class RomanToInteger {
    
    public static int romanToInt(String s) {
        
        Map<Character, Integer> map = Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000
        );
        
        // Will check each char with the following and check max or min with absolute salue
        int n = s.length();
        
        int result = 0;
        int i = 0;
        
        while (i < n) {
            if (i < n - 1 && map.get(s.charAt(i)) < map.get(s.charAt(i + 1))) {
                result += Math.abs(map.get(s.charAt(i + 1)) - map.get(s.charAt(i)));
                i += 2;
            } else {
                result += map.get(s.charAt(i));
                i++;
            }
        }
        
        return result;
        
        
    }
}
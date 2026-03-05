package com.refresh.mind.algorithms.strings;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParentheses {
    public static boolean isValid(String s) {
        
        if (s.isEmpty() || s.length() % 2 != 0) return false;
        
        
        // start have a stack
        Deque<Character> stack = new ArrayDeque<>();
//        String s = "()[]{}";
        for (char current : s.toCharArray()) {
            if (current == '(' || current == '[' || current == '{') {
                stack.add(current);
            } else {
                char top = stack.pop();     // (
                if (current == ')' && top != '(') return false;
                if (current == ']' && top != '[') return false;
                if (current == '}' && top != '{') return false;
            }
            
        }
        
        return stack.isEmpty();
    }
    
    
}

package com.refresh.mind.algorithms.strings;

import java.util.Arrays;

public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return "";
        
        Arrays.sort(strs);
        // Find the minimum length
        int lastIndex = strs.length - 1;
        int min = Math.min(strs[0].length(), strs[lastIndex].length());
        // Compare first and last
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < min; i++) {
            if (strs[0].charAt(i) != strs[lastIndex].charAt(i))
                break;
            else result.append(strs[0].charAt(i));
            
        }
        return result.toString();

//        int j = 0;
//        StringBuilder result = new StringBuilder();
//        for (int i = 0; i < strs[0].length(); i++) {
//            char currentChar = strs[0].charAt(i);
//            // Compare this value to the same index for both strings
//
//        }
//        // strs[0]   look at char [i]
//        // strs[1]    look at char [i]
//        // strs[n-1]   look at char [i]
////     if matched contirnue else return "";
//        //also stop  at length of min str length
//        return "rrrr";
    }
}
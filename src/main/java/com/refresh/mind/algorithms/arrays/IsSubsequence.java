package com.refresh.mind.algorithms.arrays;

public class IsSubsequence {
    
    public static boolean isSubsequence(String s, String t) {

//        String input = "abc";
//        String second = "ahbgdc";

//        Iam thinking of
//        I will start from 0 till input.length and will stop once any char not found
//        then will do the following
//        start with 2 pointer at input
//                a, b
//        and inplace check the same in the other string
//        s.charAt(L))        "axc"; "ahbgdc";
        int i = 0; // pointer for s
        int j = 0; // pointer for t
        
        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }
        
        return i == s.length();
    }
}
package com.refresh.mind.algorithms.strings;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ValidPalindrome {
    public static boolean isPalindrome(String s) {
        
        if (s.isEmpty())
            return true;
        int L = 0;
        int R = s.length() - 1;
        while (L < R) {
            
            while (L < R && !Character.isLetterOrDigit(s.charAt(L))) L++;
            while (L < R && !Character.isLetterOrDigit(s.charAt(R))) R--;
            
            if (Character.toLowerCase(s.charAt(L)) !=
                    Character.toLowerCase(s.charAt(R))) {
                return false;
            }
            
            L++;
            R--;
        }
        return true;
    }
    
    
    //    run this in seprate thread
    void separateThread() {
        ExecutorService executors = Executors.newFixedThreadPool(4);
        executors.submit(() ->
                isPalindrome("dhhr"));
        
        CompletableFuture completableFuture = CompletableFuture.supplyAsync(
                () -> isPalindrome("euhdh")
                , executors
        
        );
    }
}
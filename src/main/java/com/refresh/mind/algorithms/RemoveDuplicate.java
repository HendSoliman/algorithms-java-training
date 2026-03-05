package com.refresh.mind.algorithms;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class RemoveDuplicate {
    
    private static final ExecutorService executor =
            Executors.newFixedThreadPool(4);
    
    public static CompletableFuture<String> removeDuplicatesAsyncWithoutExecuote(String input) {
        return CompletableFuture.supplyAsync(

//
//                () ->
//                removeDuplicates(input))
//
                new Supplier<String>() {
                    @Override
                    public String get() {
                        return removeDuplicates(input);
                    }
                });
    }
    
    public static CompletableFuture<String> removeDuplicatesAsyncWithExecuote(String input) {
        return CompletableFuture.supplyAsync(() ->
                removeDuplicates(input), executor);
    }


//     static String removeDuplicates(String input) {
//        Set<Character> seen = new LinkedHashSet<>();
//        StringBuilder sb = new StringBuilder();
//
//        for (char c : input.toCharArray()) {
//            if (seen.add(c)) {
//                sb.append(c);
//            }
//        }
//        return sb.toString();
//    }
    
    static String removeDuplicates(String input) {
        System.out.println("Working Thread is: " + Thread.currentThread().getName());
        return input.chars().distinct()
                    .mapToObj(c -> (char) c) // Convert int to Character
                    .distinct() // Remove duplicates
                    .map(String::valueOf) // Convert Character to String
                    .collect(Collectors.joining());
        
    }
}

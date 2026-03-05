package com.refresh.mind.algorithms.Stream;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class StreamsAlgorithms {
    
    public static void main(String[] args) {
        
        
        
        removeDuplicate("absbbbb");
    }
    
    public static List<Integer> findOnlyEvenNumber(List<Integer> numbers) {
        List<Integer> nums = List.of(1, 2, 3, 4, 5);
        
        return nums.stream().filter(item -> item % 2 == 0)
                   .map(item -> item * item)
                   .collect(Collectors.toList());
        
    }
    
    String removeDuplicateAsFuture(String input) {
        return CompletableFuture.supplyAsync(() ->
                removeDuplicate(input)
        ).join();
        
    }
    
    public static String removeDuplicate(String input) {
//        "abcda"
        Set<Character> seen = new LinkedHashSet<>();
        Map<Character, Long> freq = new HashMap<>();
        
        input.chars().mapToObj(i -> (char) i).forEach(seen::add);
        String result = seen.stream().map(String::valueOf)
                            .collect(Collectors.joining());
        System.out.println(result);
//          return result;
        // 1- transform into char
        return input.chars()
                    .distinct()
                    .mapToObj(c -> String.valueOf((char) c))
                    .collect(Collectors.joining());
//
    }
    
    
    public static Map<String, Long> stringManipulation(List<String> words) {
        
        return words.stream()
                    .collect(Collectors.groupingBy(
                            word -> word,              // key = word
                            LinkedHashMap::new,        // preserve order
                            Collectors.counting()      // count occurrences
                    ));
        
        
    }
        public static Long stringManipulationAsync(List<String> words) {
        ///  logging
            CompletableFuture
                    .supplyAsync(() -> stringManipulation(words))
                    .thenAccept(result -> {
                        System.out.println("Result: " + result);
                    });
            // Apply data
            return CompletableFuture.supplyAsync(() ->
                    stringManipulation(words)).thenApply(result -> result.get("apple")).join();
            
        
    }
    
    
}

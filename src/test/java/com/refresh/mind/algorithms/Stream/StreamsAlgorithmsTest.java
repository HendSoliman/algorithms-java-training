package com.refresh.mind.algorithms.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StreamsAlgorithmsTest {
    @Test
    void streamsAlgorithmsTest() {
        List<Integer> nums = List.of(1, 2, 3, 4, 5);
        
        StreamsAlgorithms streamsAlgorithms = new StreamsAlgorithms();
        List<Integer> result = StreamsAlgorithms.findOnlyEvenNumber(nums);
        
        
        List<Integer> expectedResult = List.of(4, 16);
        // Assert
        assertEquals(2, result.size());
        assertEquals(result, expectedResult);
        
    }
    
    @Test
    void shouldRemoveDuplicatesAndPreserveOrder() {
        StreamsAlgorithms streamsAlgorithms = new StreamsAlgorithms();
        
        String input = "abcaabc";
        String result = StreamsAlgorithms.removeDuplicate(input);
        
        assertEquals("abc", result);
    }
    
    
    @Test
    @DisplayName("words to words with its lenght")
    void shouldGroupWordsByLenght() {
        StreamsAlgorithms streamsAlgorithms = new StreamsAlgorithms();
        
        List<String> words = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        
        // Act
//        Map<String, Long> result = StreamsAlgorithms.stringManuplation(words);
        // Assert result
//        {
//  "apple"  -> 3,
//  "banana" -> 2,
//  "orange" -> 1
//}
//        assertEquals(3, result.get("apple"));
        
    }
    
}
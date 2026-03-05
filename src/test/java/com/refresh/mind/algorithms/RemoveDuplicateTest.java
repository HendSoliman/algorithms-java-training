package com.refresh.mind.algorithms;

import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutionException;

import static org.junit.jupiter.api.Assertions.*;

class RemoveDuplicateTest {
    
    
    @Test
    void shouldRemoveDuplicatesAndPreserveOrder() throws ExecutionException, InterruptedException {
        String input = "abcaabc";
//        var future = RemoveDuplicate.removeDuplicatesAsyncWithoutExecuote(input);
        var future = RemoveDuplicate.removeDuplicatesAsyncWithExecuote(input);
        var result =   future.join();
        assertEquals("abc", result);
    }
    
    @Test
    void shouldHandleEmptyString() {
        assertEquals("", RemoveDuplicate.removeDuplicates(""));
    }
    
    @Test
    void shouldHandleSingleCharacter() {
        assertEquals("a", RemoveDuplicate.removeDuplicates("a"));
    }
    
    @Test
    void shouldHandleAllUniqueCharacters() {
        assertEquals("abcd", RemoveDuplicate.removeDuplicates("abcd"));
    }

}
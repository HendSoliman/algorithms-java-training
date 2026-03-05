package com.refresh.mind.java21features;

import org.junit.Test;

import java.util.Arrays;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;

public class ImprativeVsDeclartiveTest {

    @Test
    public void testRemoveDuplicateNumbers() {
        List<Integer> intList = Arrays.asList(1, 2, 3, 3, 4, 5, 4, 5, 6, 7, 8);
        var result = ImprativeVsDeclartive.removeDuplicateFromListOfIntegers(intList);

        List<Integer> expectedList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        assertEquals(expectedList, result);
    }

}
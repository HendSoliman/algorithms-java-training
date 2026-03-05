package com.refresh.mind.algorithms.strings;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Reverse String Test")
class ReverseStringTest {


    @Test
    void testReverseString() {
        // Arrange
        List<String> sampleInput = Arrays.asList("h", "e", "l", "l", "o");
        // Assert
        List<String> sampleOutput = ReverseString.revers(sampleInput);
        //Act
        assertEquals(sampleOutput, Arrays.asList("o", "l", "l", "e", "h"));
    }

    @Test
    void shouldReverseNormalString() {
        char[] input = {'h', 'e', 'l', 'l', 'o'};
        char[] expected = {'o', 'l', 'l', 'e', 'h'};

        ReverseString.reverseStringOfChar(input);

        assertArrayEquals(expected, input);
    }

    @Test
    void shouldReverseStringOfWord() {
        // Arrange
        String input = "hey";
        String expected = "yeh";
        //act
        String actual = ReverseString.reverseStringOfWord(input); //hey
        //Assert
        assertEquals(expected, actual);
    }

}
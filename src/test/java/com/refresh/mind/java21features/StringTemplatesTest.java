package com.refresh.mind.java21features;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class StringTemplatesTest {

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }


    // Add test case for the method demonstrateStringTemplates
    @Test
    public void testDemonstrateStringTemplates() {
        String expected = "My name is Hend and I am 30 years old.";
        String actual = StringTemplates.demonstrateStringTemplates("Hend", 30 );
        assertEquals(expected, actual);
    }
}
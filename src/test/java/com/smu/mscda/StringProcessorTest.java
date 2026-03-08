package com.smu.mscda;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringProcessorTest {

    @Test
    public void testCapitalizeString() {
        String input = "hello";
        String expected = "Hello";
        String actual = StringProcessor.capitalizeString(input);
        
        assertEquals(expected, actual, "The string should be capitalized correctly.");
    }

    @Test
    public void testGenerateMd5Hex() {
        String input = "hello";
        // The MD5 hash of "hello" is 5d41402abc4b2a76b9719d911017c592
        String expected = "5d41402abc4b2a76b9719d911017c592";
        String actual = StringProcessor.generateMd5Hex(input);
        
        assertEquals(expected, actual, "The MD5 hex should be generated correctly.");
    }
}

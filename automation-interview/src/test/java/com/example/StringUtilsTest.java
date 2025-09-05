package com.example;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for StringUtils.
 */
public class StringUtilsTest extends TestCase {
    
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public StringUtilsTest(String testName) {
        super(testName);
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite() {
        return new TestSuite(StringUtilsTest.class);
    }

    /**
     * Test the countWords method with various inputs
     */
    public void testCountWords() {
        // Test normal case with multiple words
        assertEquals(3, StringUtils.countWords("hello world test"));
        
        // Test single word
        assertEquals(1, StringUtils.countWords("hello"));
        
        // Test empty string
        assertEquals(0, StringUtils.countWords(""));
        
        // Test null input
        assertEquals(0, StringUtils.countWords(null));
        
        // Test string with only spaces
        assertEquals(0, StringUtils.countWords("   "));
        
        // Test string with multiple spaces between words
        assertEquals(3, StringUtils.countWords("hello    world   test"));
        
        // Test string with leading and trailing spaces
        assertEquals(2, StringUtils.countWords("  hello world  "));
    }
}
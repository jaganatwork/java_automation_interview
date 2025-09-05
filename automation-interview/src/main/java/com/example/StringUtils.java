package com.example;

/**
 * Utility class for common string operations
 */
public class StringUtils {
    
    /**
     * Checks if a string is null or empty
     * @param str the string to check
     * @return true if string is null or empty, false otherwise
     */
    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }
    
    /**
     * Reverses a string
     * @param str the string to reverse
     * @return reversed string, or null if input is null
     */
    public static String reverse(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }
    
    /**
     * Capitalizes the first letter of a string
     * @param str the string to capitalize
     * @return string with first letter capitalized, or null if input is null
     */
    public static String capitalize(String str) {
        if (isEmpty(str)) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
    
    /**
     * Counts the number of words in a string (separated by spaces)
     * @param str the string to count words in
     * @return number of words, or 0 if string is null or empty
     */
    public static int countWords(String str) {
        if (isEmpty(str)) {
            return 0;
        }
        String trimmed = str.trim();
        if (trimmed.isEmpty()) {
            return 0;
        }
        return trimmed.split("\\s+").length;
    }
}
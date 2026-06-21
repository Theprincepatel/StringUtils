package com.princepatel.stringutils;


/**
 * StringUtils - A utility library for common String operations.
 * Author: prince patel
 * Version: 1.0
 */
public class StringUtils {

    /**
     * Reverses a given string.
     * Example: reverse("hello") = "olleh"
     *
     * @param s the input string
     * @return the reversed string
     */
    public static String reverse(String s) {
        if (s == null) throw new IllegalArgumentException("Input cannot be null.");
        return new StringBuilder(s).reverse().toString();
    }

    /**
     * Checks whether a string is a palindrome (ignores case and spaces).
     * Example: isPalindrome("racecar") = true
     *
     * @param s the input string
     * @return true if palindrome, false otherwise
     */
    public static boolean isPalindrome(String s) {
        if (s == null) throw new IllegalArgumentException("Input cannot be null.");
        String cleaned = s.replaceAll("\\s+", "").toLowerCase();
        return cleaned.equals(new StringBuilder(cleaned).reverse().toString());
    }

    /**
     * Counts the number of words in a string.
     * Example: countWords("Hello World") = 2
     *
     * @param s the input string
     * @return the number of words
     */
    public static int countWords(String s) {
        if (s == null || s.trim().isEmpty()) return 0;
        return s.trim().split("\\s+").length;
    }

    /**
     * Capitalizes the first letter of each word in a string.
     * Example: capitalizeWords("hello world") = "Hello World"
     *
     * @param s the input string
     * @return the string with each word capitalized
     */
    public static String capitalizeWords(String s) {
        if (s == null || s.isEmpty()) return s;
        String[] words = s.split("\\s+");
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            result.append(Character.toUpperCase(word.charAt(0)))
                    .append(word.substring(1).toLowerCase())
                    .append(" ");
        }
        return result.toString().trim();
    }

    /**
     * Checks whether a string is null or empty.
     * Example: isNullOrEmpty("") = true
     *
     * @param s the input string
     * @return true if null or empty, false otherwise
     */
    public static boolean isNullOrEmpty(String s) {
        return s == null || s.isEmpty();
    }
}
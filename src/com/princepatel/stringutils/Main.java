package com.princepatel.stringutils;

/**
 * Main class to demonstrate StringUtils functionality.
 */
public class Main {
    public static void main(String[] args) {

        // Test reverse
        System.out.println("reverse(\"hello\") = " + StringUtils.reverse("hello"));

        // Test isPalindrome
        System.out.println("isPalindrome(\"racecar\") = " + StringUtils.isPalindrome("racecar"));
        System.out.println("isPalindrome(\"hello\") = " + StringUtils.isPalindrome("hello"));

        // Test countWords
        System.out.println("countWords(\"Hello World\") = " + StringUtils.countWords("Hello World"));

        // Test capitalizeWords
        System.out.println("capitalizeWords(\"hello world\") = " + StringUtils.capitalizeWords("hello world"));

        // Test isNullOrEmpty
        System.out.println("isNullOrEmpty(\"\") = " + StringUtils.isNullOrEmpty(""));
        System.out.println("isNullOrEmpty(\"hi\") = " + StringUtils.isNullOrEmpty("hi"));
    }
}
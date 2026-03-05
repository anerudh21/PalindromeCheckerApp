package com.palindromechecker;

public interface PalindromeStrategy {
    
    /**
     * Validates if the input string is a palindrome.
     * @param input The string to validate
     * @return true if the string is a palindrome, false otherwise
     */
    boolean check(String input);
}

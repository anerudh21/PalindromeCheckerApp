package com.palindromechecker;

/**
 * INTERFACE - PalindromeStrategy
 * Defines a contract for all palindrome checking algorithms.
 */
public interface PalindromeStrategy {
    /**
     * @param input String to validate
     * @return true if palindrome, false otherwise
     */
    boolean check(String input);
}


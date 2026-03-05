package com.palindromechecker;

/**
 * =============================================================================
 * MAIN CLASS - UseCase9RecursivePalindrome
 * =============================================================================
 * * Use Case 9: Recursive Palindrome Checker
 * * Description:
 * This class validates a palindrome using recursion.
 * * Characters are compared from the outer positions
 * moving inward using recursive calls.
 * * The recursion stops when:
 * - All characters are matched, or
 * - A mismatch is found.
 * * This use case demonstrates divide-and-conquer
 * logic using method recursion.
 * * @author Developer
 * * @version 9.0
 */
public class UseCaseNine {

    /**
     * Application entry point for UC9.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {
        String input = "radar";
        
        // Start recursion with the first and last index of the string
        boolean isPalindrome = check(input, 0, input.length() - 1);
        
        System.out.println("Input: " + input);
        System.out.println("Is palindrome? " + isPalindrome);
    }

    /**
     * Recursively checks whether a string is palindrome.
     * * @param s      Input string
     * @param start  Starting index
     * @param end    Ending index
     * @return true if palindrome, otherwise false
     */
    private static boolean check(String s, int start, int end) {
        // Base case: If start meets or exceeds end, all characters matched
        if (start >= end) {
            return true;
        }

        // Check if characters at current outer positions match
        if (s.charAt(start) != s.charAt(end)) {
            return false; // Mismatch found
        }

        // Recursive call: Move inward by incrementing start and decrementing end
        return check(s, start + 1, end - 1);
    }
}
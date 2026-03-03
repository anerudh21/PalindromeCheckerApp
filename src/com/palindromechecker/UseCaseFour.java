package com.palindromechecker;

/**
 * =============================================================================
 * MAIN CLASS - UseCase4PalindromeCheckerApp
 * =============================================================================
 * * Use Case 4: Character Array Based Validation
 * * Description:
 * This class checks whether a string is a palindrome
 * by converting the string into character array and 
 * comparing character using two pointer technique.
 * 
 * * At this stage, the application:
 * - Convert string into char array
 * - Use start and end pointers
 * - Compares characters efficiently
 * - Displays the validation result
 * 
 * * @author Developer
 * * @version 4.0
 */

public class UseCaseFour {
    /**
     * Application entry point for UC4.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {
    	String input = "radar";
    	char[] chars = input.toCharArray();
    	int start = 0;
    	int end = chars.length-1;
    	boolean isPalindrome = true;
    	
    	while (start < end) {
    		if (chars[start] != chars[end]) {
    			isPalindrome = false;
    			break;
    		}
    		start += 1;
    		end -= 1;
    	}
    	
    	System.out.println("Is palindrome? : " + isPalindrome);
    }
}
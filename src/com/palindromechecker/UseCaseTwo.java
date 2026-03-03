package com.palindromechecker;

/**
 * =============================================================================
 * MAIN CLASS - UseCase2PalindromeApp
 * =============================================================================
 * * Use Case 2: Hardcoded Palindrome Validation
 * * Description:
 * This class represents basic palindrome validation
 * using hardcoded string value.
 * 
 * * At this stage, the application:
 * - Stores a predefined string
 * - Compares characters from both ends.
 * - Determines whether a string is a plaindrome or not
 * * Displays result on console.
 * 
 * * @author Developer
 * * @version 2.0
 */

public class UseCaseTwo {
    /**
     * Application entry point for UC-2.
     * * @param args Command-line arguments
     */
    
    public static void main(String[] args) {
    	String s = "madam";
    	int len = s.length();
    	String result = "True";
    	
    	for (int i=0; i<len/2; i++) {
    		if (s.charAt(i) != s.charAt(len-1-i)) {
    			result = "False";
    			break;
    		}
    	}
    	
    	System.out.println("Is it a palindrome? : " + result);


    }
}

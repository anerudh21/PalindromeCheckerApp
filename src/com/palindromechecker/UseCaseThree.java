package com.palindromechecker;

/**
 * =============================================================================
 * MAIN CLASS - UseCase3PalindromeCheckerApp
 * =============================================================================
 * * Use Case 3: Reverse String Based Palindrome Check
 * * Description:
 * This class checks whether a string is a palindrome
 * by reversing the string and comparing it with
 * the original value.
 * * At this stage, the application:
 * - Iterates the string in reverse order
 * - Builds a reversed version
 * - Compares original and reversed strings
 * - Displays the validation result
 * * This introduces transformation-based validation.
 * * @author Developer
 * * @version 3.0
 */
import java.util.*;

public class UseCaseThree {
    /**
     * Application entry point for UC3.
     * * @param args Command-line arguments
     */
    public static void main(String[] args) {
    	Scanner inp = new Scanner(System.in);
    	System.out.println("Enter a string: ");
        String original = inp.nextLine(); 
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }
        
        System.out.println("Original : "+ original);
        System.out.println("Reversed : "+ reversed);

        if (original.equalsIgnoreCase(reversed)) {
            System.out.println("Is palindrome? : True");
        } else {
            System.out.println("Is palindrome? : False");
        }
    }
}
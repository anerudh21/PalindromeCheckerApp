package com.palindromechecker;
import java.util.*;

/**
 * =============================================================================
 * MAIN CLASS - UseCase12PalindromeCheckerApp
 * =============================================================================
 * Use Case 12: Strategy Pattern for Palindrome Algorithms
 * Description:
 * This class demonstrates how different palindrome validation algorithms 
 * can be selected dynamically at runtime using the Strategy Design Pattern.
 * * The focus is purely on algorithm interchangeability and extensible design.
 * * @author Developer
 * @version 12.0
 */

public class UseCaseTwelve {
    public static void main(String[] args) {
        String word = "racecar";
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter your strategy: ");
        String s = sc.nextLine();
        
        //PalindromeStrategy strategy = new StackStrategy();
        if (s.equalsIgnoreCase("deque")) {
        	PalindromeStrategy strategy = new DequeStrategy();
            boolean isPalindrome = strategy.check(word);
            System.out.println("Input: "+ word);
            System.out.println("Is palindrome? " + isPalindrome);
        }
        else if (s.equalsIgnoreCase("stack")){
        	PalindromeStrategy strategy = new StackStrategy(); 
            boolean isPalindrome = strategy.check(word);
            System.out.println("Input: "+ word);
            System.out.println("Is palindrome? " + isPalindrome);
        }
        else {
        	System.out.println("Invalid strategy provided");
        }

    }
}
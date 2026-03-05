package com.palindromechecker;

import java.util.Scanner;

/**
 * UseCaseThirteenPalindromeCheckerApp
 * Checks how fast different palindrome strategies are.
 * It measures the time taken for each method to run.
 * @author Developer
 * @version 13.0
 */
public class UseCaseThirteen {

    /**
     * The main method to run the check.
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();
        
        String normalizedInput = input.toLowerCase();

        System.out.println("Input: " + input);

        // Compare both strategies using a loop and advanced switch expressions
        for (int choice = 1; choice <= 2; choice++) {
            
            // Choose strategy
            PalindromeStrategy strategy = switch (choice) {
                case 1 -> new StackStrategy();
                case 2 -> new DequeStrategy();
                default -> throw new IllegalArgumentException("Unexpected strategy choice: " + choice);
            };

            // Get strategy name
            String strategyName = switch (choice) {
                case 1 -> "Stack Strategy";
                case 2 -> "Deque Strategy";
                default -> "Unknown Strategy";
            };

            // Record start time
            long startTime = System.nanoTime(); 
            
            // Execute algorithm
            boolean isPalindrome = strategy.check(normalizedInput);
            
            // Record end time
            long endTime = System.nanoTime();
            
            // Calculate total execution time
            long executionTime = endTime - startTime; 

            // Display benchmarking results
            System.out.println("\n--- " + strategyName + " ---");
            System.out.println("Is Palindrome? " + isPalindrome);
            System.out.println("Execution Time: " + executionTime + " ns");
        }
    }
}
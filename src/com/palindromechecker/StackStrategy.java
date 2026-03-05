package com.palindromechecker;

import java.util.Stack;

/**
 * CLASS - StackStrategy
 * Implements palindrome validation using a Stack.
 */
public class StackStrategy implements PalindromeStrategy {
    @Override
    public boolean check(String input) {
        Stack<Character> stack = new Stack<>();

        // Push characters onto the stack
        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        // Pop and compare with the original sequence
        for (char c : input.toCharArray()) {
            if (c != stack.pop()) {
                return false;
            }
        }
        return true;
    }
}

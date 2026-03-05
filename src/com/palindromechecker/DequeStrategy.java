package com.palindromechecker;

import java.util.*;
/**
 * CLASS - DequeStrategy
 * Implements optimized bidirectional traversal using a Deque.
 */
public class DequeStrategy implements PalindromeStrategy {
    @Override
    public boolean check(String input) {
        Deque<Character> deque = new ArrayDeque<>();

        // Fill the deque with characters
        for (char c : input.toCharArray()) {
            deque.addLast(c);
        }

        // Compare by removing from both ends
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }
        return true;
    }
}
package com.leetcode.medium.level;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class ValidParentheses {

    public static boolean isValid(String s) {

        // Map of opening → closing brackets
        Map<Character, Character> map = new HashMap<>();
        map.put('(', ')');
        map.put('{', '}');
        map.put('[', ']');

        // Use Deque as a stack
        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : s.toCharArray()) {

            // If opening bracket (key in map)
            if (map.containsKey(ch)) {
                stack.push(ch);
            }
            // If closing bracket
            else {

                // If no matching opening bracket
                if (stack.isEmpty()) {
                    return false;
                }

                char open = stack.pop();

                // Check if correct matching pair
                if (map.get(open) != ch) {
                    return false;
                }
            }
        }

        // If stack is empty → valid
        return stack.isEmpty();
    }

    // Test
    public static void main(String[] args) {
        System.out.println(isValid("()"));       // true
        System.out.println(isValid("()[]{}"));   // true
        System.out.println(isValid("(]"));       // false
        System.out.println(isValid("([])"));     // true
        System.out.println(isValid("([)]"));     // false
    }

}

import java.util.*;

class Solution {

    /*
     * Day 75 - LeetCode
     * Problem: Resulting String
     *
     * Approach:
     * 1. Use a stack to process characters from left to right.
     * 2. Compare the current character with the stack's top.
     * 3. If they are adjacent alphabet characters, remove the top.
     * 4. Otherwise, push the current character.
     * 5. Return the remaining characters.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(n)
     *
     * Date Solved: 5 December 2026
     */

    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);

                // Check circular alphabet adjacency.
                if (Math.abs(ch - top) == 1
                        || Math.abs(ch - top) == 25) {

                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}

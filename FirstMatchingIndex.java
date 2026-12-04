class Solution {

    /*
     * Day 74 - LeetCode
     * Problem: First Matching Index
     *
     * Approach:
     * 1. Calculate the first half of the string.
     * 2. Compare characters from the beginning and end.
     * 3. Return the first index where both characters match.
     * 4. If no matching pair exists, return -1.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(1)
     *
     * Date Solved: 4 December 2026
     */

    public int firstMatchingIndex(String s) {
        int n = s.length();
        int limit = (n + 1) / 2;

        for (int i = 0; i < limit; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) {
                return i;
            }
        }

        return -1;
    }
}

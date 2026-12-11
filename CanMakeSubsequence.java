// Day 81 - LeetCode
// Problem: Can Make Subsequence
// Check whether s can become a subsequence of t by incrementing
// at most one character in t, with 'z' wrapping around to 'a'.
//
// Approach:
// 1. Build a left array storing the earliest matching positions
//    of characters of s in t.
// 2. If all characters match directly, return true.
// 3. Build a right array storing the latest matching positions
//    by traversing both strings backwards.
// 4. Try skipping one character of s and check whether the
//    remaining prefix and suffix can fit around one position in t.
// 5. If there is an available position, return true.
//
// Time Complexity: O(n + m)
// Space Complexity: O(n)

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m + 1) return false;
        if (n == 0) return true;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, -1);

        // Find earliest matching positions from left to right
        int p = 0;

        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }

            if (p == m) break;

            left[i] = p++;
        }

        // All characters already match
        if (left[n - 1] != -1) {
            return true;
        }

        // Find latest matching positions from right to left
        p = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (p >= 0 && t.charAt(p) != s.charAt(i)) {
                p--;
            }

            if (p < 0) break;

            right[i] = p--;
        }

        // Check whether one character can be replaced
        for (int i = 0; i < n; i++) {
            if ((i == 0 || left[i - 1] != -1) &&
                (i == n - 1 || right[i + 1] != -1)) {

                int L = (i == 0) ? -1 : left[i - 1];
                int R = (i == n - 1) ? m : right[i + 1];

                if (L + 1 < R) {
                    return true;
                }
            }
        }

        return false;
    }
}

// Day 88 - LeetCode
// Problem: Longest Arithmetic Subsequence After Change
// Find the longest arithmetic subarray after changing at most
// one element.
//
// Approach:
// 1. Build an array of adjacent differences.
// 2. Use sentinel values at both ends.
// 3. Calculate equal-difference run lengths from left and right.
// 4. Try changing each internal element to bridge two differences.
// 5. Combine compatible left and right runs.
// 6. Return the maximum valid length.
//
// Time Complexity: O(n)
// Space Complexity: O(n)

import java.util.*;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 2) {
            return n;
        }

        int m = n + 1;
        long[] d = new long[m];

        // Build adjacent differences
        for (int i = 1; i < n; i++) {
            d[i] = (long) nums[i] - nums[i - 1];
        }

        // Sentinels: use values that cannot match valid differences
        d[0] = Long.MIN_VALUE;
        d[m - 1] = Long.MAX_VALUE;

        int[] left = new int[m];
        int[] right = new int[m];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Equal-difference runs from left to right
        for (int j = 1; j < m; j++) {
            if (d[j] == d[j - 1]) {
                left[j] = left[j - 1] + 1;
            }
        }

        // Equal-difference runs from right to left
        for (int j = m - 2; j >= 0; j--) {
            if (d[j] == d[j + 1]) {
                right[j] = right[j + 1] + 1;
            }
        }

        int maxLeft = 0;

        for (int value : left) {
            maxLeft = Math.max(maxLeft, value);
        }

        int ans = maxLeft + 1;

        // Try changing each internal element
        for (int j = 1; j < m - 2; j++) {
            long sum = d[j] + d[j + 1];

            int l = (2 * d[j - 1] == sum)
                    ? left[j - 1] : 0;

            int r = (2 * d[j + 2] == sum)
                    ? right[j + 2] : 0;

            ans = Math.max(ans, l + 2 + r);
        }

        return Math.min(ans, n - 1) + 1;
    }
}

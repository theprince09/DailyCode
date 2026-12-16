// Day 87 - LeetCode
// Problem: Longest Subarray
// Find the longest non-decreasing contiguous subarray after
// removing at most one element.
//
// Approach:
// 1. Calculate non-decreasing run lengths from left to right.
// 2. Calculate non-decreasing run lengths from right to left.
// 3. Try removing each element and joining the runs on both sides.
// 4. If the boundary elements can connect, combine both runs.
// 5. Otherwise, retain the larger side and add one.
// 6. Return the maximum possible length.
//
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];

        // Non-decreasing run lengths ending at each index
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i - 1] <= nums[i]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Non-decreasing run lengths starting at each index
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = Math.max(left[n - 1], right[0]);

        // Consider removing each element
        for (int i = 0; i < n; i++) {
            int L = (i == 0) ? 0 : left[i - 1];
            int R = (i == n - 1) ? 0 : right[i + 1];

            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans, L + R);
            } else {
                ans = Math.max(ans, Math.max(L, R));
            }
        }

        return ans;
    }
}

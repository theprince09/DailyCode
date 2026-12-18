// Day 89 - LeetCode
// Problem: Minimum Cost to Divide Array
// Divide the array into contiguous subarrays while minimizing
// the total cost of all subarrays.
//
// Approach:
// 1. Build prefix sums for nums and cost.
// 2. Use dp[i] to store the minimum cost to process the first i elements.
// 3. Consider every possible starting index l of the last subarray.
// 4. Calculate the base cost and the cost contributed by the current segment.
// 5. Update dp[r] with the minimum possible cost.
//
// Time Complexity: O(n^2)
// Space Complexity: O(n)

import java.util.Arrays;

class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] P = new long[n + 1];
        long[] C = new long[n + 1];

        // Prefix sums
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        // DP initialization
        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        // Try every possible starting position
        for (int l = 0; l < n; l++) {
            long base = dp[l] + (long) k * (C[n] - C[l]);

            for (int r = l + 1; r <= n; r++) {
                long candidate =
                    base + P[r] * (C[r] - C[l]);

                dp[r] = Math.min(dp[r], candidate);
            }
        }

        return dp[n];
    }
}

// Day 78 - LeetCode
// Problem: Minimum Average Difference
// Find the index where the absolute difference between the
// average of the left subarray and the right subarray is minimum.
//
// Approach:
// 1. Calculate the total sum of the array.
// 2. Maintain a running prefix sum (left).
// 3. Calculate the left and right averages at every index.
// 4. Update the answer whenever a smaller difference is found.
// 5. If the right subarray is empty, its average is 0.
//
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long total = 0;
        for (int num : nums) {
            total += num;
        }

        long left = 0;
        long best = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            left += nums[i];

            long leftAvg = left / (i + 1);
            long rightAvg = (total - left) / Math.max(n - i - 1, 1);

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < best) {
                best = diff;
                ans = i;
            }
        }

        return ans;
    }
}

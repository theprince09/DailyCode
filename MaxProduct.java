// Day 83 - LeetCode
// Problem: Maximum Product of Two Elements
// Find the maximum product of two distinct elements after
// subtracting 1 from each element's absolute value and multiplying.
//
// Approach:
// 1. Find the largest and second-largest absolute values.
// 2. Multiply both values.
// 3. Multiply the result by 10^5.
//
// Time Complexity: O(n)
// Space Complexity: O(1)

class Solution {
    public int maxProduct(int[] nums) {
        int a = 0, b = 0;

        // Find the two largest absolute values
        for (int num : nums) {
            int x = Math.abs(num);

            if (x > a) {
                b = a;
                a = x;
            } else if (x > b) {
                b = x;
            }
        }

        return a * b * 100000;
    }
}

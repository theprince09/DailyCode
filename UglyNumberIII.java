class Solution {

    /*
     * Day 71 - LeetCode
     * Problem: Ugly Number III
     *
     * Approach:
     * 1. Calculate LCM of every pair and all three numbers.
     * 2. Use binary search to find the nth ugly number.
     * 3. Apply inclusion-exclusion to count valid numbers.
     * 4. If count >= n, search the left half.
     * 5. Otherwise, search the right half.
     *
     * Time Complexity: O(log(n * min(a, b, c)))
     * Space Complexity: O(1)
     *
     * Date Solved: 1 December 2026
     */

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(a, bc);

        long left = 1;
        long right = (long) n * Math.min(a, Math.min(b, c));

        // Binary search for the nth ugly number.
        while (left < right) {
            long mid = left + (right - left) / 2;

            if (count(mid, a, b, c, ab, ac, bc, abc) >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        return (int) left;
    }

    // Calculate Least Common Multiple.
    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    // Calculate Greatest Common Divisor.
    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    // Count numbers divisible by a, b, or c.
    private long count(
            long x,
            long a, long b, long c,
            long ab, long ac, long bc, long abc) {

        return x / a + x / b + x / c
                - x / ab - x / ac - x / bc
                + x / abc;
    }
}

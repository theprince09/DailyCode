// Day 85 - LeetCode
// Problem: Count Fertile Pyramids in a Land
// Count all possible upright and inverted pyramids consisting
// entirely of cells containing 1.
//
// Approach:
// 1. Create a helper method to count pyramids in one direction.
// 2. Maintain the previous and current row DP arrays.
// 3. For each cell containing 1, find the minimum DP value
//    among its three adjacent cells in the previous row.
// 4. Add this value to the current DP cell and total answer.
// 5. Reverse the grid vertically to count inverted pyramids.
//
// Time Complexity: O(m * n)
// Space Complexity: O(n)

class Solution {
    private int count(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int ans = 0;
        int[] prev = new int[n];

        for (int r = 0; r < m; r++) {
            int[] curr = grid[r].clone();

            for (int c = 1; c < n - 1; c++) {
                if (grid[r][c] == 1) {
                    int above = Math.min(
                        prev[c - 1],
                        Math.min(prev[c], prev[c + 1])
                    );

                    curr[c] += above;
                    ans += above;
                }
            }

            prev = curr;
        }

        return ans;
    }

    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        int[][] reversed = new int[m][n];

        // Reverse the grid vertically
        for (int r = 0; r < m; r++) {
            reversed[r] = grid[m - 1 - r].clone();
        }

        // Count upright and inverted pyramids
        return count(grid) + count(reversed);
    }
}

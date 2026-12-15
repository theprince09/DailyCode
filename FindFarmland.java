// Day 86 - LeetCode
// Problem: Find All Groups of Farmland
// Identify rectangular groups of farmland and return their
// top-left and bottom-right coordinates.
//
// Approach:
// 1. Traverse the entire grid.
// 2. Identify the top-left corner of each farmland group.
// 3. A cell is a top-left corner if its top and left neighbours
//    are either out of bounds or contain 0.
// 4. Find the bottom boundary by moving downward.
// 5. Find the right boundary by moving rightward.
// 6. Store the coordinates [top, left, bottom, right].
//
// Time Complexity: O(m * n)
// Space Complexity: O(k) for the result, excluding output space.

import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;

        List<int[]> ans = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {

                if (land[r][c] == 1 &&
                    (r == 0 || land[r - 1][c] == 0) &&
                    (c == 0 || land[r][c - 1] == 0)) {

                    int bottom = r;
                    int right = c;

                    // Find bottom boundary
                    while (bottom + 1 < m &&
                           land[bottom + 1][c] == 1) {
                        bottom++;
                    }

                    // Find right boundary
                    while (right + 1 < n &&
                           land[r][right + 1] == 1) {
                        right++;
                    }

                    ans.add(new int[]{r, c, bottom, right});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);
    }
}

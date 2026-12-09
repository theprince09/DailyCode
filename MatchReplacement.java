// Day 79 - LeetCode
// Problem: Match Substring After Replacement
// Check whether sub can match any substring of s by replacing
// characters according to the given mappings.
//
// Approach:
// 1. Create a 2D boolean array to store allowed character mappings.
// 2. Mark every character as mappable to itself.
// 3. Store all the given old -> new mappings.
// 4. Try matching sub at every possible starting index in s.
// 5. If every character matches using the mapping table, return true.
//
// Time Complexity: O(128^2 + n * m)
// Space Complexity: O(128^2)

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canMap = new boolean[128][128];

        // Every character can match itself
        for (int c = 0; c < 128; c++) {
            canMap[c][c] = true;
        }

        // Store allowed mappings
        for (char[] mapping : mappings) {
            char oldChar = mapping[0];
            char newChar = mapping[1];

            canMap[oldChar][newChar] = true;
        }

        int n = s.length();
        int m = sub.length();

        // Try every possible starting position
        for (int i = 0; i <= n - m; i++) {
            int j = 0;

            while (j < m &&
                   canMap[sub.charAt(j)][s.charAt(i + j)]) {
                j++;
            }

            if (j == m) {
                return true;
            }
        }

        return false;
    }
}

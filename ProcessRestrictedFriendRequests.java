import java.util.*;

class Solution {

    /*
     * Day 69 - LeetCode
     * Problem: Process Restricted Friend Requests
     *
     * Approach:
     * 1. Use DSU to maintain connected friend groups.
     * 2. Use BitSet to represent members of each group.
     * 3. Maintain a banned BitSet for each group's restrictions.
     * 4. Before merging two groups, check whether their members
     *    violate any restriction.
     * 5. If valid, merge their DSU roots and update both BitSets.
     *
     * Time Complexity: O((n + r + q) * n / 64) approximately
     * Space Complexity: O(n^2 / 64)
     *
     * Date Solved: 29 November 2026
     */

    private int[] parent;
    private BitSet[] friends;
    private BitSet[] banned;

    // Find representative with path compression.
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(
            int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        friends = new BitSet[n];
        banned = new BitSet[n];

        // Initialize DSU and BitSets.
        for (int i = 0; i < n; i++) {
            parent[i] = i;

            friends[i] = new BitSet(n);
            friends[i].set(i);

            banned[i] = new BitSet(n);
        }

        // Store restrictions in both directions.
        for (int[] restriction : restrictions) {
            int x = restriction[0];
            int y = restriction[1];

            banned[x].set(y);
            banned[y].set(x);
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = find(requests[i][0]);
            int v = find(requests[i][1]);

            // Already in the same friend group.
            if (u == v) {
                result[i] = true;
                continue;
            }

            // Check whether merging violates a restriction.
            boolean valid = !friends[u].intersects(banned[v]);

            if (valid) {
                // Merge the two groups.
                parent[v] = u;

                friends[u].or(friends[v]);
                banned[u].or(banned[v]);
            }

            result[i] = valid;
        }

        return result;
    }
}

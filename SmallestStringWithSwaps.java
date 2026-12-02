import java.util.*;

class Solution {

    /*
     * Day 72 - LeetCode
     * Problem: Smallest String With Swaps
     *
     * Approach:
     * 1. Initialize DSU for every character index.
     * 2. Union indices that can be swapped.
     * 3. Group indices according to their connected components.
     * 4. Collect characters belonging to each component.
     * 5. Sort indices and characters independently.
     * 6. Place the smallest characters at the smallest indices.
     *
     * Time Complexity: O(n + p + n log n)
     * Space Complexity: O(n)
     *
     * Date Solved: 2 December 2026
     */

    private int[] parent;
    private int[] rank;

    // Find the representative with path compression.
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Merge two connected components.
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        // Union by rank.
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }

    public String smallestStringWithSwaps(
            String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];
        rank = new int[n];

        // Initialize DSU.
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices that can be swapped.
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group characters by their component root.
        Map<Integer, List<Character>> groups = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            groups.computeIfAbsent(
                root, key -> new ArrayList<>()
            ).add(s.charAt(i));
        }

        // Sort characters in every component.
        for (List<Character> chars : groups.values()) {
            Collections.sort(chars);
        }

        // Track the next smallest character for each component.
        Map<Integer, Integer> indexMap = new HashMap<>();

        char[] result = s.toCharArray();

        // Reconstruct the lexicographically smallest string.
        for (int i = 0; i < n; i++) {
            int root = find(i);

            List<Character> chars = groups.get(root);

            int position = indexMap.getOrDefault(root, 0);

            result[i] = chars.get(position);

            indexMap.put(root, position + 1);
        }

        return new String(result);
    }
}

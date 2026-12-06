import java.util.*;

class Solution {

    /*
     * Day 76 - LeetCode
     * Problem: Valid Arrangement of Pairs
     *
     * Approach:
     * 1. Build a reverse adjacency list where into[b] stores all
     *    starting vertices of edges ending at b.
     * 2. Calculate the outgoing degree of every vertex.
     * 3. Find the Eulerian path starting vertex:
     *    - A vertex with more incoming than outgoing edges.
     *    - Otherwise, use any vertex from the graph.
     * 4. Use a stack to traverse and remove edges.
     * 5. Add edges to the answer while backtracking.
     * 6. Return the resulting Eulerian path.
     *
     * Time Complexity: O(E)
     * Space Complexity: O(V + E)
     *
     * Date Solved: 6 December 2026
     */

    public int[][] validArrangement(int[][] pairs) {

        // Reverse adjacency list.
        Map<Integer, List<Integer>> into = new HashMap<>();

        // Outgoing degree of each vertex.
        Map<Integer, Integer> exits = new HashMap<>();

        for (int[] pair : pairs) {
            int a = pair[0];
            int b = pair[1];

            into.computeIfAbsent(b, key -> new ArrayList<>()).add(a);

            exits.put(a, exits.getOrDefault(a, 0) + 1);
        }

        // Find the starting vertex.
        int start = pairs[0][0];

        for (int b : into.keySet()) {
            int incoming = into.get(b).size();
            int outgoing = exits.getOrDefault(b, 0);

            if (incoming > outgoing) {
                start = b;
                break;
            }
        }

        // Hierholzer's algorithm using a stack.
        List<int[]> ans = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();

        stack.push(start);

        while (!stack.isEmpty()) {

            int current = stack.peek();
            List<Integer> starts = into.get(current);

            if (starts != null && !starts.isEmpty()) {

                // Consume an incoming edge in reverse.
                stack.push(starts.remove(starts.size() - 1));

            } else {

                int a = stack.pop();

                if (!stack.isEmpty()) {
                    int b = stack.peek();

                    ans.add(new int[]{a, b});
                }
            }
        }

        // Convert the result into an array.
        int[][] result = new int[ans.size()][2];

        for (int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }

        return result;
    }
}

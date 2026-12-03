import java.util.*;

class Solution {

    /*
     * Day 73 - LeetCode
     * Problem: Sort Items by Groups Respecting Dependencies
     *
     * Approach:
     * 1. Assign a unique group ID to every ungrouped item.
     * 2. Build item-level and group-level directed graphs.
     * 3. Perform topological sorting on individual items.
     * 4. Perform topological sorting on groups.
     * 5. If either graph contains a cycle, return an empty array.
     * 6. Distribute items into group buckets using item order.
     * 7. Combine buckets according to group order.
     *
     * Time Complexity: O(n + m + E)
     * Space Complexity: O(n + m + E)
     *
     * Date Solved: 3 December 2026
     */

    public int[] sortItems(
            int n,
            int m,
            int[] group,
            List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items.
        int totalGroups = m;
        int[] gMap = group.clone();

        for (int i = 0; i < n; i++) {
            if (gMap[i] == -1) {
                gMap[i] = totalGroups++;
            }
        }

        // Build item and group adjacency lists.
        List<List<Integer>> itemAdj = new ArrayList<>();
        List<List<Integer>> groupAdj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }

        for (int i = 0; i < totalGroups; i++) {
            groupAdj.add(new ArrayList<>());
        }

        int[] itemIndeg = new int[n];
        int[] groupIndeg = new int[totalGroups];

        // Construct dependency graphs.
        for (int v = 0; v < n; v++) {
            int gv = gMap[v];

            for (int u : beforeItems.get(v)) {

                itemAdj.get(u).add(v);
                itemIndeg[v]++;

                int gu = gMap[u];

                if (gu != gv) {
                    groupAdj.get(gu).add(gv);
                    groupIndeg[gv]++;
                }
            }
        }

        // Topological sort for individual items.
        List<Integer> itemOrder =
                topoSort(itemAdj, itemIndeg, n);

        if (itemOrder.isEmpty()) {
            return new int[0];
        }

        // Topological sort for groups.
        List<Integer> groupOrder =
                topoSort(groupAdj, groupIndeg, totalGroups);

        if (groupOrder.isEmpty()) {
            return new int[0];
        }

        // Distribute items into their respective group buckets.
        List<List<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            buckets.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            buckets.get(gMap[item]).add(item);
        }

        // Combine buckets according to group ordering.
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : buckets.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm for topological sorting.
    private List<Integer> topoSort(
            List<List<Integer>> adj,
            int[] indegree,
            int size) {

        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>();

        // Add all nodes with zero indegree.
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int u = queue.poll();
            order.add(u);

            for (int v : adj.get(u)) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        // A cycle exists if not all nodes were processed.
        return order.size() == size ? order : new ArrayList<>();
    }
}

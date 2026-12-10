// Day 80 - LeetCode
// Problem: Array Change
// Replace elements in the array according to the given operations.
//
// Approach:
// 1. Create a HashMap to store each number and its index.
// 2. Process operations one by one.
// 3. Find the index of oldVal using the HashMap.
// 4. Replace nums[index] with newVal.
// 5. Update the HashMap by removing oldVal and storing newVal.
//
// Time Complexity: O(n + m)
// Space Complexity: O(n)

import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> valInd = new HashMap<>();

        // Store each value with its index
        for (int i = 0; i < nums.length; i++) {
            valInd.put(nums[i], i);
        }

        // Process replacement operations
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            if (valInd.containsKey(oldVal)) {
                int idx = valInd.get(oldVal);

                nums[idx] = newVal;

                valInd.put(newVal, idx);
                valInd.remove(oldVal);
            }
        }

        return nums;
    }
}

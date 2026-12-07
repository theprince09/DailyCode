// Day 77 - LeetCode
// Problem: Minimum Buckets
// Place the minimum number of buckets so that every hamster ('H')
// has at least one adjacent bucket ('.').

import java.util.*;

class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int i = 0;

        while (i < n) {
            if (hamsters.charAt(i) != 'H') {
                i++;
                continue;
            }

            // Prefer placing a bucket on the right
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                buckets++;
                i += 2;
            }
            // Otherwise, use an existing empty spot on the left
            else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                buckets++;
            }
            // No adjacent empty spot available
            else {
                return -1;
            }

            i++;
        }

        return buckets;
    }
}

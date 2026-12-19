// Problem: Check If String Is a Prefix of Array
// Check whether s can be formed by concatenating the first
// k words of the given words array.
//
// Approach:
// 1. Maintain a pointer i in string s.
// 2. Traverse words one by one.
// 3. Check whether the current word fits within the remaining
//    characters of s.
// 4. Compare each character with s.
// 5. Return true when all characters of s are matched.
// 6. Return false if a mismatch occurs or words are exhausted.
//
// Time Complexity: O(n + total characters in words)
// Space Complexity: O(1)

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;

        for (String word : words) {

            // Check if the word exceeds remaining string length
            if (word.length() > s.length() - i) {
                return false;
            }

            // Compare characters
            for (int j = 0; j < word.length(); j++) {
                if (s.charAt(i) != word.charAt(j)) {
                    return false;
                }

                i++;
            }

            // Entire string has been matched
            if (i == s.length()) {
                return true;
            }
        }

        return false;
    }
}

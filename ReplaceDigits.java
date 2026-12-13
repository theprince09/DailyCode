// Day 84 - LeetCode
// Problem: Replace All Digits with Characters
// Replace every digit with a character obtained by shifting
// the previous character forward by the digit's value.
//
// Approach:
// 1. Convert the string into a character array.
// 2. Traverse odd indices where digits are present.
// 3. Convert each digit into its numeric value.
// 4. Add that value to the previous character.
// 5. Return the updated string.
//
// Time Complexity: O(n)
// Space Complexity: O(n)

class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            int shift = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + shift);
        }

        return new String(chars);
    }
}

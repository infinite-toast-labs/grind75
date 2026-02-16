package grind75.problems.hard;

/**
 * LeetCode #76 - Minimum Window Substring
 *
 * Difficulty: Hard
 * Category:   String, Hash Table, Sliding Window
 * Link:       https://leetcode.com/problems/minimum-window-substring/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given two strings s and t of lengths m and n respectively, return the minimum
 * window substring of s such that every character in t (including duplicates)
 * is included in the window. If there is no such substring, return the empty
 * string "".
 *
 * The testcases will be generated such that the answer is unique.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  s = "ADOBECODEBANC", t = "ABC"
 * Output: "BANC"
 * Explanation: The minimum window substring "BANC" includes 'A', 'B', and 'C'
 * from string t.
 *
 * Input:  s = "a", t = "a"
 * Output: "a"
 * Explanation: The entire string s is the minimum window.
 *
 * Input:  s = "a", t = "aa"
 * Output: ""
 * Explanation: Both 'a's from t must be included in the window. Since the
 * largest window of s only has one 'a', return empty string.
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - m == s.length
 * - n == t.length
 * - 1 <= m, n <= 10^5
 * - s and t consist of uppercase and lowercase English letters.
 *
 * Follow up: Could you find an algorithm that runs in O(m + n) time?
 *
 * ─────────────────────────────────────────────
 * Notes:
 *
 * Intuition:
 *
 *
 * Approach:
 *
 *
 * Complexity:
 * - Time:
 * - Space:
 */
public class MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        MinimumWindowSubstring solution = new MinimumWindowSubstring();
        String result = solution.minWindow("ADOBECODEBANC", "ABC");
        System.out.println("Input:    s = \"ADOBECODEBANC\", t = \"ABC\"");
        System.out.println("Output:   " + result);
        System.out.println("Expected: BANC");
    }
}

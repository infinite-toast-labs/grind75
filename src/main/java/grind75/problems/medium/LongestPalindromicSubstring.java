package grind75.problems.medium;

/**
 * LeetCode #5 - Longest Palindromic Substring
 *
 * Difficulty: Medium
 * Category:   String, Dynamic Programming
 * Link:       https://leetcode.com/problems/longest-palindromic-substring/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given a string s, return the longest palindromic substring in s.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  s = "babad"
 * Output: "bab"
 * Explanation: "aba" is also a valid answer.
 *
 * Input:  s = "cbbd"
 * Output: "bb"
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 * - s consist of only digits and English letters.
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
public class LongestPalindromicSubstring {

    public String longestPalindrome(String s) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        LongestPalindromicSubstring solution = new LongestPalindromicSubstring();
        String result = solution.longestPalindrome("babad");
        System.out.println("Input:    s = \"babad\"");
        System.out.println("Output:   " + result);
        System.out.println("Expected: \"bab\" or \"aba\"");
    }
}

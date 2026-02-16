package grind75.problems.easy;

/**
 * LeetCode #242 - Valid Anagram
 *
 * Difficulty: Easy
 * Category:   String, Hash Table, Sorting
 * Link:       https://leetcode.com/problems/valid-anagram/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given two strings s and t, return true if t is an anagram of s, and false
 * otherwise.
 *
 * An Anagram is a word or phrase formed by rearranging the letters of a
 * different word or phrase, typically using all the original letters exactly
 * once.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  s = "anagram", t = "nagaram"
 * Output: true
 *
 * Input:  s = "rat", t = "car"
 * Output: false
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= s.length, t.length <= 5 * 10^4
 * - s and t consist of lowercase English letters.
 *
 * Follow up: What if the inputs contain Unicode characters? How would you
 * adapt your solution to such a case?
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
public class ValidAnagram {

    public boolean isAnagram(String s, String t) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        ValidAnagram solution = new ValidAnagram();
        boolean result = solution.isAnagram("anagram", "nagaram");
        System.out.println("Input:    s = \"anagram\", t = \"nagaram\"");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}

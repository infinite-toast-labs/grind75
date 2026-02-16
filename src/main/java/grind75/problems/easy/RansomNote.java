package grind75.problems.easy;

/**
 * LeetCode #383 - Ransom Note
 *
 * Difficulty: Easy
 * Category:   Hash Table, String
 * Link:       https://leetcode.com/problems/ransom-note/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given two strings ransomNote and magazine, return true if ransomNote can be
 * constructed by using the letters from magazine and false otherwise.
 *
 * Each letter in magazine can only be used once in ransomNote.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  ransomNote = "a", magazine = "b"
 * Output: false
 *
 * Input:  ransomNote = "aa", magazine = "ab"
 * Output: false
 *
 * Input:  ransomNote = "aa", magazine = "aab"
 * Output: true
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= ransomNote.length, magazine.length <= 10^5
 * - ransomNote and magazine consist of lowercase English letters.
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
public class RansomNote {

    public boolean canConstruct(String ransomNote, String magazine) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        RansomNote solution = new RansomNote();
        boolean result = solution.canConstruct("aa", "aab");
        System.out.println("Input:    ransomNote = \"aa\", magazine = \"aab\"");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}

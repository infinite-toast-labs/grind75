package grind75.problems.medium;

import java.util.List;

/**
 * LeetCode #438 - Find All Anagrams in a String
 *
 * Difficulty: Medium
 * Category:   String, Hash Table, Sliding Window
 * Link:       https://leetcode.com/problems/find-all-anagrams-in-a-string/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given two strings s and p, return an array of all the start indices of p's
 * anagrams in s. You may return the answer in any order.
 *
 * An anagram is a word or phrase formed by rearranging the letters of a
 * different word or phrase, typically using all the original letters exactly
 * once.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  s = "cbaebabacd", p = "abc"
 * Output: [0,6]
 * Explanation:
 * The substring with start index = 0 is "cba", which is an anagram of "abc".
 * The substring with start index = 6 is "bac", which is an anagram of "abc".
 *
 * Input:  s = "abab", p = "ab"
 * Output: [0,1,2]
 * Explanation:
 * The substring with start index = 0 is "ab", which is an anagram of "ab".
 * The substring with start index = 1 is "ba", which is an anagram of "ab".
 * The substring with start index = 2 is "ab", which is an anagram of "ab".
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= s.length, p.length <= 3 * 10^4
 * - s and p consist of lowercase English letters.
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
public class FindAllAnagramsInString {

    public List<Integer> findAnagrams(String s, String p) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        FindAllAnagramsInString solution = new FindAllAnagramsInString();
        List<Integer> result = solution.findAnagrams("cbaebabacd", "abc");
        System.out.println("Input:    s = \"cbaebabacd\", p = \"abc\"");
        System.out.println("Output:   " + result);
        System.out.println("Expected: [0, 6]");
    }
}

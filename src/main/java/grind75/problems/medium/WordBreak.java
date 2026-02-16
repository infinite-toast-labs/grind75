package grind75.problems.medium;

import java.util.List;

/**
 * LeetCode #139 - Word Break
 *
 * Difficulty: Medium
 * Category:   String, Dynamic Programming, Trie, Hash Table
 * Link:       https://leetcode.com/problems/word-break/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * Given a string s and a dictionary of strings wordDict, return true if s can
 * be segmented into a space-separated sequence of one or more dictionary words.
 *
 * Note that the same word in the dictionary may be reused multiple times in the
 * segmentation.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:  s = "leetcode", wordDict = ["leet","code"]
 * Output: true
 * Explanation: Return true because "leetcode" can be segmented as "leet code".
 *
 * Input:  s = "applepenapple", wordDict = ["apple","pen"]
 * Output: true
 * Explanation: Return true because "applepenapple" can be segmented as
 * "apple pen apple". Note that you are allowed to reuse a dictionary word.
 *
 * Input:  s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
 * Output: false
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= s.length <= 300
 * - 1 <= wordDict.length <= 1000
 * - 1 <= wordDict[i].length <= 20
 * - s and wordDict[i] consist of only lowercase English letters.
 * - All the strings of wordDict are unique.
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
public class WordBreak {

    public boolean wordBreak(String s, List<String> wordDict) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        WordBreak solution = new WordBreak();
        boolean result = solution.wordBreak("leetcode", List.of("leet", "code"));
        System.out.println("Input:    s = \"leetcode\", wordDict = [\"leet\",\"code\"]");
        System.out.println("Output:   " + result);
        System.out.println("Expected: true");
    }
}

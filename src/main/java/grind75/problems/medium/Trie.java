package grind75.problems.medium;

/**
 * LeetCode #208 - Implement Trie (Prefix Tree)
 *
 * Difficulty: Medium
 * Category:   String, Trie, Design
 * Link:       https://leetcode.com/problems/implement-trie-prefix-tree/
 *
 * ─────────────────────────────────────────────
 * Problem:
 *
 * A trie (pronounced as "try") or prefix tree is a tree data structure used
 * to efficiently store and retrieve keys in a dataset of strings. There are
 * various applications of this data structure, such as autocomplete and
 * spellchecker.
 *
 * Implement the Trie class:
 *
 * - Trie() Initializes the trie object.
 * - void insert(String word) Inserts the string word into the trie.
 * - boolean search(String word) Returns true if the string word is in the
 *   trie (i.e., was inserted before), and false otherwise.
 * - boolean startsWith(String prefix) Returns true if there is a previously
 *   inserted string word that has the prefix prefix, and false otherwise.
 *
 * ─────────────────────────────────────────────
 * Examples:
 *
 * Input:
 *   ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
 *   [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
 * Output:
 *   [null, null, true, false, true, null, true]
 *
 * Explanation:
 *   Trie trie = new Trie();
 *   trie.insert("apple");
 *   trie.search("apple");   // return True
 *   trie.search("app");     // return False
 *   trie.startsWith("app"); // return True
 *   trie.insert("app");
 *   trie.search("app");     // return True
 *
 * ─────────────────────────────────────────────
 * Constraints:
 *
 * - 1 <= word.length, prefix.length <= 2000
 * - word and prefix consist only of lowercase English letters.
 * - At most 3 * 10^4 calls in total will be made to insert, search, and
 *   startsWith.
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
public class Trie {

    public Trie() {
        // TODO: initialize your data structure here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public void insert(String word) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public boolean search(String word) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public boolean startsWith(String prefix) {
        // TODO: implement your solution here
        throw new UnsupportedOperationException("Not implemented yet");
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.insert("apple");
        System.out.println("insert(\"apple\")");
        System.out.println("search(\"apple\"):   " + trie.search("apple") + " (expected: true)");
        System.out.println("search(\"app\"):     " + trie.search("app") + " (expected: false)");
        System.out.println("startsWith(\"app\"): " + trie.startsWith("app") + " (expected: true)");
        trie.insert("app");
        System.out.println("insert(\"app\")");
        System.out.println("search(\"app\"):     " + trie.search("app") + " (expected: true)");
    }
}

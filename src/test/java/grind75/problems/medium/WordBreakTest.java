package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("DynamicProgramming")
@Tag("Trie")
@Tag("HashTable")
@DisplayName("LeetCode #139 - Word Break")
class WordBreakTest {

    private WordBreak solution;

    @BeforeEach
    void setUp() {
        solution = new WordBreak();
    }

    @Test
    @DisplayName("Example 1: \"leetcode\" with [\"leet\",\"code\"] → true")
    void example1() {
        assertTrue(solution.wordBreak("leetcode", List.of("leet", "code")));
    }

    @Test
    @DisplayName("Example 2: \"applepenapple\" with [\"apple\",\"pen\"] → true")
    void example2() {
        assertTrue(solution.wordBreak("applepenapple", List.of("apple", "pen")));
    }

    @Test
    @DisplayName("Example 3: \"catsandog\" with [\"cats\",\"dog\",\"sand\",\"and\",\"cat\"] → false")
    void example3() {
        assertFalse(solution.wordBreak("catsandog", List.of("cats", "dog", "sand", "and", "cat")));
    }

    @Test
    @DisplayName("Single character match: \"a\" with [\"a\"] → true")
    void singleCharMatch() {
        assertTrue(solution.wordBreak("a", List.of("a")));
    }

    @Test
    @DisplayName("Single character no match: \"b\" with [\"a\"] → false")
    void singleCharNoMatch() {
        assertFalse(solution.wordBreak("b", List.of("a")));
    }

    @Test
    @DisplayName("Reuse same word: \"aaaa\" with [\"a\",\"aa\"] → true")
    void reuseWord() {
        assertTrue(solution.wordBreak("aaaa", List.of("a", "aa")));
    }

    @Test
    @DisplayName("Cannot segment: \"abcd\" with [\"a\",\"abc\",\"b\",\"cd\"] → true")
    void segmentable() {
        assertTrue(solution.wordBreak("abcd", List.of("a", "abc", "b", "cd")));
    }
}

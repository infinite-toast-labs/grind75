package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("HashTable")
@Tag("Greedy")
@DisplayName("LeetCode #409 - Longest Palindrome")
class LongestPalindromeTest {

    private LongestPalindrome solution;

    @BeforeEach
    void setUp() {
        solution = new LongestPalindrome();
    }

    @Test
    @DisplayName("Example 1: s=\"abccccdd\" → 7")
    void example1() {
        assertEquals(7, solution.longestPalindrome("abccccdd"));
    }

    @Test
    @DisplayName("Example 2: s=\"a\" → 1")
    void example2() {
        assertEquals(1, solution.longestPalindrome("a"));
    }

    @Test
    @DisplayName("All same characters: s=\"aaaa\" → 4")
    void allSame() {
        assertEquals(4, solution.longestPalindrome("aaaa"));
    }

    @Test
    @DisplayName("All unique characters: s=\"abcdef\" → 1")
    void allUnique() {
        assertEquals(1, solution.longestPalindrome("abcdef"));
    }

    @Test
    @DisplayName("Case sensitive: s=\"Aa\" → 1")
    void caseSensitive() {
        assertEquals(1, solution.longestPalindrome("Aa"));
    }

    @Test
    @DisplayName("Mixed case pairs: s=\"AaAa\" → 3")
    void mixedCasePairs() {
        assertEquals(3, solution.longestPalindrome("AaAa"));
    }

    @Test
    @DisplayName("All pairs: s=\"aabb\" → 4")
    void allPairs() {
        assertEquals(4, solution.longestPalindrome("aabb"));
    }
}

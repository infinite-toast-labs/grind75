package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("DynamicProgramming")
@DisplayName("LeetCode #5 - Longest Palindromic Substring")
class LongestPalindromicSubstringTest {

    private LongestPalindromicSubstring solution;

    @BeforeEach
    void setUp() {
        solution = new LongestPalindromicSubstring();
    }

    @Test
    @DisplayName("Example 1: \"babad\" → \"bab\" or \"aba\"")
    void example1() {
        String result = solution.longestPalindrome("babad");
        assertTrue(Set.of("bab", "aba").contains(result));
    }

    @Test
    @DisplayName("Example 2: \"cbbd\" → \"bb\"")
    void example2() {
        assertEquals("bb", solution.longestPalindrome("cbbd"));
    }

    @Test
    @DisplayName("Single character: \"a\" → \"a\"")
    void singleChar() {
        assertEquals("a", solution.longestPalindrome("a"));
    }

    @Test
    @DisplayName("All same characters: \"aaaa\" → \"aaaa\"")
    void allSame() {
        assertEquals("aaaa", solution.longestPalindrome("aaaa"));
    }

    @Test
    @DisplayName("Entire string is palindrome: \"racecar\" → \"racecar\"")
    void entirePalindrome() {
        assertEquals("racecar", solution.longestPalindrome("racecar"));
    }

    @Test
    @DisplayName("No repeating characters: \"abcde\" → single character")
    void noRepeats() {
        String result = solution.longestPalindrome("abcde");
        assertEquals(1, result.length());
    }

    @Test
    @DisplayName("Even-length palindrome: \"abccba\" → \"abccba\"")
    void evenLength() {
        assertEquals("abccba", solution.longestPalindrome("abccba"));
    }
}

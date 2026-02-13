package grind75.problems.hard;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("HashTable")
@Tag("SlidingWindow")
@DisplayName("LeetCode #76 - Minimum Window Substring")
class MinimumWindowSubstringTest {

    private MinimumWindowSubstring solution;

    @BeforeEach
    void setUp() {
        solution = new MinimumWindowSubstring();
    }

    @Test
    @DisplayName("Example 1: s=\"ADOBECODEBANC\", t=\"ABC\" -> \"BANC\"")
    void example1() {
        assertEquals("BANC", solution.minWindow("ADOBECODEBANC", "ABC"));
    }

    @Test
    @DisplayName("Example 2: s=\"a\", t=\"a\" -> \"a\"")
    void example2() {
        assertEquals("a", solution.minWindow("a", "a"));
    }

    @Test
    @DisplayName("Example 3: s=\"a\", t=\"aa\" -> \"\"")
    void example3() {
        assertEquals("", solution.minWindow("a", "aa"));
    }

    @Test
    @DisplayName("No valid window: s=\"abc\", t=\"z\" -> \"\"")
    void noValidWindow() {
        assertEquals("", solution.minWindow("abc", "z"));
    }

    @Test
    @DisplayName("Entire string is the window: s=\"abc\", t=\"abc\" -> \"abc\"")
    void entireString() {
        assertEquals("abc", solution.minWindow("abc", "abc"));
    }

    @Test
    @DisplayName("Duplicate chars in t: s=\"aaaaaaaaaaaabbbbbcdd\", t=\"abcdd\" -> \"abbbbbcdd\"")
    void duplicateCharsInT() {
        assertEquals("abbbbbcdd", solution.minWindow("aaaaaaaaaaaabbbbbcdd", "abcdd"));
    }

    @Test
    @DisplayName("Single character match: s=\"ab\", t=\"b\" -> \"b\"")
    void singleCharMatch() {
        assertEquals("b", solution.minWindow("ab", "b"));
    }
}

package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("HashTable")
@Tag("SlidingWindow")
@DisplayName("LeetCode #3 - Longest Substring Without Repeating Characters")
class LongestSubstringWithoutRepeatingCharactersTest {

    private LongestSubstringWithoutRepeatingCharacters solution;

    @BeforeEach
    void setUp() {
        solution = new LongestSubstringWithoutRepeatingCharacters();
    }

    @Test
    @DisplayName("Example 1: s=\"abcabcbb\" → 3")
    void example1() {
        assertEquals(3, solution.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    @DisplayName("Example 2: s=\"bbbbb\" → 1")
    void example2() {
        assertEquals(1, solution.lengthOfLongestSubstring("bbbbb"));
    }

    @Test
    @DisplayName("Example 3: s=\"pwwkew\" → 3")
    void example3() {
        assertEquals(3, solution.lengthOfLongestSubstring("pwwkew"));
    }

    @Test
    @DisplayName("Empty string: s=\"\" → 0")
    void emptyString() {
        assertEquals(0, solution.lengthOfLongestSubstring(""));
    }

    @Test
    @DisplayName("Single character: s=\"a\" → 1")
    void singleCharacter() {
        assertEquals(1, solution.lengthOfLongestSubstring("a"));
    }

    @Test
    @DisplayName("All unique: s=\"abcdef\" → 6")
    void allUnique() {
        assertEquals(6, solution.lengthOfLongestSubstring("abcdef"));
    }

    @Test
    @DisplayName("With spaces and symbols: s=\"a b c\" → 3")
    void withSpaces() {
        assertEquals(3, solution.lengthOfLongestSubstring("a b c"));
    }
}

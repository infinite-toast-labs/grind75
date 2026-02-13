package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("HashTable")
@Tag("Sorting")
@DisplayName("LeetCode #242 - Valid Anagram")
class ValidAnagramTest {

    private ValidAnagram solution;

    @BeforeEach
    void setUp() {
        solution = new ValidAnagram();
    }

    @Test
    @DisplayName("Example 1: s=\"anagram\", t=\"nagaram\" -> true")
    void example1() {
        assertTrue(solution.isAnagram("anagram", "nagaram"));
    }

    @Test
    @DisplayName("Example 2: s=\"rat\", t=\"car\" -> false")
    void example2() {
        assertFalse(solution.isAnagram("rat", "car"));
    }

    @Test
    @DisplayName("Single character same: s=\"a\", t=\"a\" -> true")
    void singleCharacterSame() {
        assertTrue(solution.isAnagram("a", "a"));
    }

    @Test
    @DisplayName("Single character different: s=\"a\", t=\"b\" -> false")
    void singleCharacterDifferent() {
        assertFalse(solution.isAnagram("a", "b"));
    }

    @Test
    @DisplayName("Different lengths: s=\"ab\", t=\"a\" -> false")
    void differentLengths() {
        assertFalse(solution.isAnagram("ab", "a"));
    }

    @Test
    @DisplayName("Same characters different counts: s=\"aacc\", t=\"ccac\" -> false")
    void sameCharsDifferentCounts() {
        assertFalse(solution.isAnagram("aacc", "ccac"));
    }

    @Test
    @DisplayName("All same letters: s=\"aaa\", t=\"aaa\" -> true")
    void allSameLetters() {
        assertTrue(solution.isAnagram("aaa", "aaa"));
    }
}

package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("HashTable")
@Tag("String")
@DisplayName("LeetCode #383 - Ransom Note")
class RansomNoteTest {

    private RansomNote solution;

    @BeforeEach
    void setUp() {
        solution = new RansomNote();
    }

    @Test
    @DisplayName("Example 1: ransomNote=\"a\", magazine=\"b\" → false")
    void example1() {
        assertFalse(solution.canConstruct("a", "b"));
    }

    @Test
    @DisplayName("Example 2: ransomNote=\"aa\", magazine=\"ab\" → false")
    void example2() {
        assertFalse(solution.canConstruct("aa", "ab"));
    }

    @Test
    @DisplayName("Example 3: ransomNote=\"aa\", magazine=\"aab\" → true")
    void example3() {
        assertTrue(solution.canConstruct("aa", "aab"));
    }

    @Test
    @DisplayName("Empty ransom note: ransomNote=\"\", magazine=\"abc\" → true")
    void emptyRansomNote() {
        assertTrue(solution.canConstruct("", "abc"));
    }

    @Test
    @DisplayName("Exact match: ransomNote=\"abc\", magazine=\"abc\" → true")
    void exactMatch() {
        assertTrue(solution.canConstruct("abc", "abc"));
    }

    @Test
    @DisplayName("Magazine too short: ransomNote=\"abcd\", magazine=\"abc\" → false")
    void magazineTooShort() {
        assertFalse(solution.canConstruct("abcd", "abc"));
    }

    @Test
    @DisplayName("Repeated characters: ransomNote=\"aaa\", magazine=\"aaab\" → true")
    void repeatedCharacters() {
        assertTrue(solution.canConstruct("aaa", "aaab"));
    }
}

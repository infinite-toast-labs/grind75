package grind75.problems.medium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("HashTable")
@Tag("SlidingWindow")
@DisplayName("LeetCode #438 - Find All Anagrams in a String")
class FindAllAnagramsInStringTest {

    private FindAllAnagramsInString solution;

    @BeforeEach
    void setUp() {
        solution = new FindAllAnagramsInString();
    }

    @Test
    @DisplayName("Example 1: s=\"cbaebabacd\", p=\"abc\" → [0,6]")
    void example1() {
        assertEquals(List.of(0, 6), solution.findAnagrams("cbaebabacd", "abc"));
    }

    @Test
    @DisplayName("Example 2: s=\"abab\", p=\"ab\" → [0,1,2]")
    void example2() {
        assertEquals(List.of(0, 1, 2), solution.findAnagrams("abab", "ab"));
    }

    @Test
    @DisplayName("No anagrams found: s=\"abcdefg\", p=\"xyz\" → []")
    void noAnagrams() {
        assertEquals(List.of(), solution.findAnagrams("abcdefg", "xyz"));
    }

    @Test
    @DisplayName("p longer than s: s=\"ab\", p=\"abc\" → []")
    void pLongerThanS() {
        assertEquals(List.of(), solution.findAnagrams("ab", "abc"));
    }

    @Test
    @DisplayName("Exact match: s=\"abc\", p=\"abc\" → [0]")
    void exactMatch() {
        assertEquals(List.of(0), solution.findAnagrams("abc", "abc"));
    }

    @Test
    @DisplayName("Single character: s=\"aaaa\", p=\"a\" → [0,1,2,3]")
    void singleChar() {
        assertEquals(List.of(0, 1, 2, 3), solution.findAnagrams("aaaa", "a"));
    }

    @Test
    @DisplayName("All same letters: s=\"aaa\", p=\"aa\" → [0,1]")
    void allSameLetters() {
        assertEquals(List.of(0, 1), solution.findAnagrams("aaa", "aa"));
    }
}

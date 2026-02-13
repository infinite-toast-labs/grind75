package grind75.problems.easy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Tag("String")
@Tag("TwoPointers")
@DisplayName("LeetCode #125 - Valid Palindrome")
class ValidPalindromeTest {

    private ValidPalindrome solution;

    @BeforeEach
    void setUp() {
        solution = new ValidPalindrome();
    }

    @Test
    @DisplayName("Example 1: \"A man, a plan, a canal: Panama\" -> true")
    void example1() {
        assertTrue(solution.isPalindrome("A man, a plan, a canal: Panama"));
    }

    @Test
    @DisplayName("Example 2: \"race a car\" -> false")
    void example2() {
        assertFalse(solution.isPalindrome("race a car"));
    }

    @Test
    @DisplayName("Example 3: \" \" -> true")
    void example3() {
        assertTrue(solution.isPalindrome(" "));
    }

    @Test
    @DisplayName("Single character: \"a\" -> true")
    void singleCharacter() {
        assertTrue(solution.isPalindrome("a"));
    }

    @Test
    @DisplayName("With numbers: \"0P\" -> false")
    void withNumbers() {
        assertFalse(solution.isPalindrome("0P"));
    }

    @Test
    @DisplayName("Numeric palindrome: \"12321\" -> true")
    void numericPalindrome() {
        assertTrue(solution.isPalindrome("12321"));
    }

    @Test
    @DisplayName("Only non-alphanumeric: \",.!\" -> true")
    void onlyNonAlphanumeric() {
        assertTrue(solution.isPalindrome(",.!"));
    }
}
